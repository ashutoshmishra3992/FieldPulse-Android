package com.appsnweb.fieldpulse.android.feature.tasks.domain.model

enum class TaskStatus { PENDING, IN_PROGRESS, COMPLETED }

data class Task(
    val id: String,
    val title: String,
    val description: String?,
    val status: TaskStatus,
    val isPendingSync: Boolean
)