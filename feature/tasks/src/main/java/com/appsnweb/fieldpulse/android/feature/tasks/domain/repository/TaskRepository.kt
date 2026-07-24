package com.appsnweb.fieldpulse.android.feature.tasks.domain.repository

import com.appsnweb.fieldpulse.android.feature.tasks.domain.model.Task
import com.appsnweb.fieldpulse.android.feature.tasks.domain.model.TaskStatus
import kotlinx.coroutines.flow.Flow

interface TaskRepository {
    fun observeTasks(): Flow<List<Task>>
    suspend fun refreshTasks(): Result<Unit>
    suspend fun updateTaskStatus(taskId: String, newStatus: TaskStatus): Any
    suspend fun syncPendingMutations()
}