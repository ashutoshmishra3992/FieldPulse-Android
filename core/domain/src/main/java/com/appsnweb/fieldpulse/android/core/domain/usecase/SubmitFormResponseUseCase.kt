package com.appsnweb.fieldpulse.android.core.domain.usecase

import com.appsnweb.fieldpulse.android.core.domain.repository.TaskRepository
import javax.inject.Inject

class SubmitFormResponseUseCase @Inject constructor(
    private val taskRepository: TaskRepository
) {
    suspend operator fun invoke(taskId: String, formResponseJson: String): Result<Unit> {
        return taskRepository.submitFormResponse(taskId, formResponseJson)
    }
}