package com.appsnweb.fieldpulse.android.core.domain.usecase

import com.appsnweb.fieldpulse.android.core.domain.repository.TaskRepository
import com.appsnweb.fieldpulse.android.core.model.TaskStatus
import javax.inject.Inject

class UpdateTaskStatusUseCase @Inject constructor(
    private val taskRepository: TaskRepository
) {
    suspend operator fun invoke(taskId: String, newStatus: TaskStatus): Result<Unit> {
        return taskRepository.updateTaskStatus(taskId, newStatus)
    }
}