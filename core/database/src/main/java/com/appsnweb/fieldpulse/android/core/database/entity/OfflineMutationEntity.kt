package com.appsnweb.fieldpulse.android.core.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "offline_mutations")
data class OfflineMutationEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val taskId: String,
    val mutationType: String, // "UPDATE_STATUS" or "SUBMIT_FORM"
    val status: String? = null,
    val formResponse: String? = null,
    val clientTimestamp: String,
    val createdAtMillis: Long = System.currentTimeMillis()
)