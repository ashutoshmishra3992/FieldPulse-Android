package com.appsnweb.fieldpulse.android.core.network.dto

import com.google.gson.annotations.SerializedName

data class TaskResponseDto(
    @SerializedName("id") val id: String,
    @SerializedName("title") val title: String,
    @SerializedName("description") val description: String?,
    @SerializedName("status") val status: String,
    @SerializedName("assignedUserId") val assignedUserId: String?,
    @SerializedName("latitude") val latitude: Double?,
    @SerializedName("longitude") val longitude: Double?,
    @SerializedName("formSchema") val formSchema: String?,
    @SerializedName("formResponse") val formResponse: String?,
    @SerializedName("version") val version: Int,
    @SerializedName("updatedAt") val updatedAt: String,
    @SerializedName("createdAt") val createdAt: String
)

data class CreateTaskRequestDto(
    @SerializedName("title") val title: String,
    @SerializedName("description") val description: String?,
    @SerializedName("latitude") val latitude: Double?,
    @SerializedName("longitude") val longitude: Double?,
    @SerializedName("formSchema") val formSchema: String?
)

data class OfflineMutationDto(
    @SerializedName("taskId") val taskId: String,
    @SerializedName("mutationType") val mutationType: String, // UPDATE_STATUS or SUBMIT_FORM
    @SerializedName("status") val status: String? = null,
    @SerializedName("formResponse") val formResponse: String? = null,
    @SerializedName("clientTimestamp") val clientTimestamp: String
)

data class SyncTasksRequestDto(
    @SerializedName("mutations") val mutations: List<OfflineMutationDto>
)

data class SyncTasksResponseDto(
    @SerializedName("processedMutations") val processedMutations: Int,
    @SerializedName("updatedTasks") val updatedTasks: List<TaskResponseDto>
)