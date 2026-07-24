package com.appsnweb.fieldpulse.android.feature.tasks.data.api

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.Path

interface TaskApiService {
    @GET("api/v1/tasks")
    suspend fun getAssignedTasks(): Response<List<TaskDto>>

    @PATCH("api/v1/tasks/{id}/status")
    suspend fun updateTaskStatus(
        @Path("id") taskId: String,
        @Body request: UpdateTaskStatusRequest
    ): Response<Unit>
}