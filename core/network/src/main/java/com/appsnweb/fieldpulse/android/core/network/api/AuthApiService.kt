package com.appsnweb.fieldpulse.android.core.network.api

import com.appsnweb.fieldpulse.android.core.network.dto.AuthResponse
import com.appsnweb.fieldpulse.android.core.network.dto.LoginRequest
import com.appsnweb.fieldpulse.android.core.network.dto.RegisterRequest
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApiService {

    @POST("api/v1/auth/register")
    suspend fun register(
        @Body request: RegisterRequest
    ): Response<AuthResponse>

    @POST("api/v1/auth/login")
    suspend fun login(
        @Body request: LoginRequest
    ): Response<AuthResponse>
}