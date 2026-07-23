package com.appsnweb.fieldpulse.android.core.domain.usecase

import com.appsnweb.fieldpulse.android.core.domain.repository.TaskRepository
import javax.inject.Inject

class SyncPendingMutationsUseCase @Inject constructor(
    private val taskRepository: TaskRepository
) {
    suspend operator fun invoke(): Result<Int> {
        return taskRepository.syncPendingMutations()
    }
}