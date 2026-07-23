package com.appsnweb.fieldpulse.android.core.network.api

import com.appsnweb.fieldpulse.android.core.network.dto.CreateTaskRequestDto
import com.appsnweb.fieldpulse.android.core.network.dto.SyncTasksRequestDto
import com.appsnweb.fieldpulse.android.core.network.dto.SyncTasksResponseDto
import com.appsnweb.fieldpulse.android.core.network.dto.TaskResponseDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface TaskApiService {

    @GET("api/v1/tasks")
    suspend fun getAssignedTasks(): Response<List<TaskResponseDto>>

    @POST("api/v1/tasks")
    suspend fun createTask(
        @Body request: CreateTaskRequestDto
    ): Response<TaskResponseDto>

    @POST("api/v1/tasks/sync")
    suspend fun syncOfflineMutations(
        @Body request: SyncTasksRequestDto
    ): Response<SyncTasksResponseDto>
}