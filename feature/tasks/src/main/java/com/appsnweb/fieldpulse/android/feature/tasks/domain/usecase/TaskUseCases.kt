package com.appsnweb.fieldpulse.android.feature.tasks.domain.usecase

import com.appsnweb.fieldpulse.android.feature.tasks.domain.model.Task
import com.appsnweb.fieldpulse.android.feature.tasks.domain.model.TaskStatus
import com.appsnweb.fieldpulse.android.feature.tasks.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObserveTasksUseCase @Inject constructor(private val repository: TaskRepository) {
    operator fun invoke(): Flow<List<Task>> = repository.observeTasks()
}

class RefreshTasksUseCase @Inject constructor(private val repository: TaskRepository) {
    suspend operator fun invoke() = repository.refreshTasks()
}

class UpdateTaskStatusUseCase @Inject constructor(private val repository: TaskRepository) {
    suspend operator fun invoke(taskId: String, status: TaskStatus) {
        repository.updateTaskStatus(taskId, status)
    }
}