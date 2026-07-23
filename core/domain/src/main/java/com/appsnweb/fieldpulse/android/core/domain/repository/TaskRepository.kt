package com.appsnweb.fieldpulse.android.core.domain.repository

import com.appsnweb.fieldpulse.android.core.model.Task
import com.appsnweb.fieldpulse.android.core.model.TaskStatus
import kotlinx.coroutines.flow.Flow

interface TaskRepository {
    /**
     * Observes local database tasks as a real-time Flow (Single Source of Truth).
     */
    fun getAssignedTasksStream(): Flow<List<Task>>

    /**
     * Fetches fresh tasks from GCP backend and updates the local Room database.
     */
    suspend fun fetchRemoteTasks(): Result<Unit>

    /**
     * Updates task status locally and enqueues an offline mutation if offline.
     */
    suspend fun updateTaskStatus(taskId: String, status: TaskStatus): Result<Unit>

    /**
     * Submits dynamic form responses locally and enqueues an offline mutation if offline.
     */
    suspend fun submitFormResponse(taskId: String, formResponseJson: String): Result<Unit>

    /**
     * Replays queued offline mutations to GCP when network connectivity is restored.
     */
    suspend fun syncPendingMutations(): Result<Int>
}