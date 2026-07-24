package com.appsnweb.fieldpulse.android.feature.tasks.data.mapper

import com.appsnweb.fieldpulse.android.core.database.entity.TaskEntity
import com.appsnweb.fieldpulse.android.feature.tasks.data.api.TaskDto
import com.appsnweb.fieldpulse.android.feature.tasks.domain.model.Task
import com.appsnweb.fieldpulse.android.feature.tasks.domain.model.TaskStatus

fun TaskDto.toEntity(): TaskEntity {
    return TaskEntity(
        id = id,
        title = title,
        description = description,
        status = status,
        version = version,
        updatedAt = updatedAt,
        createdAt = updatedAt,
        assignedUserId = null,
        latitude = null,
        longitude = null,
        formSchema = null,
        formResponse = null,
        isPendingSync = false
    )
}

fun TaskEntity.toDomain(): Task {
    return Task(
        id = id,
        title = title,
        description = description,
        status = runCatching { TaskStatus.valueOf(status) }.getOrDefault(TaskStatus.PENDING),
        isPendingSync = isPendingSync
    )
}