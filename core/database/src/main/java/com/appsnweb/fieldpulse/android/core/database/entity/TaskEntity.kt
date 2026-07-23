package com.appsnweb.fieldpulse.android.core.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tasks")
data class TaskEntity(
    @PrimaryKey val id: String,
    val title: String,
    val description: String?,
    val status: String,
    val assignedUserId: String?,
    val latitude: Double?,
    val longitude: Double?,
    val formSchema: String?,
    val formResponse: String?,
    val version: Int,
    val updatedAt: String,
    val createdAt: String,
    val isPendingSync: Boolean = false // Quick visual flag for unsynced local changes
)