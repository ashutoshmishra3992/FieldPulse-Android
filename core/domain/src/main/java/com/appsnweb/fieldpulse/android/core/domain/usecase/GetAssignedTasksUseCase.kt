package com.appsnweb.fieldpulse.android.core.domain.usecase

import com.appsnweb.fieldpulse.android.core.domain.repository.TaskRepository
import com.appsnweb.fieldpulse.android.core.model.Task
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetAssignedTasksUseCase @Inject constructor(
    private val taskRepository: TaskRepository
) {
    operator fun invoke(): Flow<List<Task>> {
        return taskRepository.getAssignedTasksStream()
    }
}