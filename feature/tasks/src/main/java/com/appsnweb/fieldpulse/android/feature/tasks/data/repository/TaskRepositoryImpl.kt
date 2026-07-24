package com.appsnweb.fieldpulse.android.feature.tasks.data.repository

import com.appsnweb.fieldpulse.android.core.database.dao.MutationDao
import com.appsnweb.fieldpulse.android.core.database.dao.TaskDao
import com.appsnweb.fieldpulse.android.core.database.entity.OfflineMutationEntity
import com.appsnweb.fieldpulse.android.core.network.dispatchers.ApplicationScope
import com.appsnweb.fieldpulse.android.core.network.dispatchers.Dispatcher
import com.appsnweb.fieldpulse.android.core.network.dispatchers.FieldPulseDispatchers
import com.appsnweb.fieldpulse.android.core.network.observer.ConnectivityObserver
import com.appsnweb.fieldpulse.android.feature.tasks.data.api.TaskApiService
import com.appsnweb.fieldpulse.android.feature.tasks.data.api.UpdateTaskStatusRequest
import com.appsnweb.fieldpulse.android.feature.tasks.data.mapper.toDomain
import com.appsnweb.fieldpulse.android.feature.tasks.data.mapper.toEntity
import com.appsnweb.fieldpulse.android.feature.tasks.domain.model.Task
import com.appsnweb.fieldpulse.android.feature.tasks.domain.model.TaskStatus
import com.appsnweb.fieldpulse.android.feature.tasks.domain.repository.TaskRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.time.Instant
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TaskRepositoryImpl @Inject constructor(
    private val api: TaskApiService,
    private val taskDao: TaskDao,
    private val mutationDao: MutationDao,
    private val connectivityObserver: ConnectivityObserver,
    @Dispatcher(FieldPulseDispatchers.IO) private val ioDispatcher: CoroutineDispatcher,
    @ApplicationScope private val appScope: CoroutineScope
) : TaskRepository {

    init {
        // Automatically sync when network becomes available
        appScope.launch(ioDispatcher) {
            connectivityObserver.observe().collect { status ->
                if (status == ConnectivityObserver.Status.Available) {
                    syncPendingMutations()
                }
            }
        }
    }

    override fun observeTasks(): Flow<List<Task>> {
        return taskDao.observeAllTasks().map { entities -> entities.map { it.toDomain() } }
    }

    override suspend fun refreshTasks(): Result<Unit> = withContext(ioDispatcher) {
        runCatching {
            val response = api.getAssignedTasks()
            if (response.isSuccessful && response.body() != null) {
                // Keep local pending edits intact by not overwriting them during refresh
                val remoteTasks = response.body()!!.map { it.toEntity() }
                val pendingMutations = mutationDao.getPendingMutations().map { it.taskId }.toSet()
                val tasksToSave = remoteTasks.filterNot { pendingMutations.contains(it.id) }
                taskDao.upsertTasks(tasksToSave)
            } else {
                throw Exception("Failed to fetch tasks")
            }
        }
    }

    override suspend fun updateTaskStatus(taskId: String, newStatus: TaskStatus) = withContext(ioDispatcher) {
        // 1. Optimistic UI Update
        taskDao.updateTaskStatusLocally(taskId, newStatus.name)

        // 2. Queue Offline Mutation
        mutationDao.insertMutation(
            OfflineMutationEntity(
                taskId = taskId,
                mutationType = "UPDATE_STATUS",
                status = newStatus.name,
                clientTimestamp = Instant.now().toString()
            )
        )

        // 3. Attempt immediate sync in background
        appScope.launch(ioDispatcher) { syncPendingMutations() }
    }

    override suspend fun syncPendingMutations() = withContext(ioDispatcher) {
        val mutations = mutationDao.getPendingMutations()
        if (mutations.isEmpty()) return@withContext

        val successfulMutationIds = mutableListOf<Long>()

        for (mutation in mutations) {
            try {
                if (mutation.mutationType == "UPDATE_STATUS" && mutation.status != null) {
                    val response = api.updateTaskStatus(
                        taskId = mutation.taskId,
                        request = UpdateTaskStatusRequest(mutation.status ?: "")
                    )
                    if (response.isSuccessful) {
                        successfulMutationIds.add(mutation.id)
                    } else {
                        break // Stop syncing on first API failure to maintain FIFO order
                    }
                }
            } catch (e: Exception) {
                break // Stop on network exception
            }
        }

        // Cleanup successful mutations
        if (successfulMutationIds.isNotEmpty()) {
            mutationDao.deleteMutations(successfulMutationIds)
            // Re-fetch to clear the `isPendingSync` flag from the local DB
            refreshTasks()
        }
    }
}