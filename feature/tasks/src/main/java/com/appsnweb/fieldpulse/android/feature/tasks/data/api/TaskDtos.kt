package com.appsnweb.fieldpulse.android.feature.tasks.data.api

import com.google.gson.annotations.SerializedName

data class TaskDto(
    @SerializedName("id") val id: String,
    @SerializedName("title") val title: String,
    @SerializedName("description") val description: String?,
    @SerializedName("status") val status: String,
    @SerializedName("version") val version: Int,
    @SerializedName("updatedAt") val updatedAt: String
)

data class UpdateTaskStatusRequest(
    @SerializedName("status") val status: String
)