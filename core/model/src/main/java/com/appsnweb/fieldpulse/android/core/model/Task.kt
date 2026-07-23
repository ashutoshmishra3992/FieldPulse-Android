package com.appsnweb.fieldpulse.android.core.model

enum class TaskStatus {
    PENDING,
    IN_PROGRESS,
    COMPLETED,
    CANCELLED
}

data class Task(
    val id: String,
    val title: String,
    val description: String?,
    val status: TaskStatus,
    val assignedUserId: String?,
    val latitude: Double?,
    val longitude: Double?,
    val formSchema: String?,
    val formResponse: String?,
    val version: Int,
    val updatedAt: String,
    val createdAt: String,
    val isPendingSync: Boolean = false
)