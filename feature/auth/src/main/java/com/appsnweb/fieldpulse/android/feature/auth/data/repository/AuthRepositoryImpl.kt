package com.appsnweb.fieldpulse.android.feature.auth.data.repository

import com.appsnweb.fieldpulse.android.core.network.token.TokenManager
import com.appsnweb.fieldpulse.android.feature.auth.data.api.AuthApiService
import com.appsnweb.fieldpulse.android.feature.auth.data.api.LoginRequest
import com.appsnweb.fieldpulse.android.feature.auth.data.api.RegisterRequest
import com.appsnweb.fieldpulse.android.feature.auth.domain.repository.AuthRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepositoryImpl @Inject constructor(
    private val authApiService: AuthApiService,
    private val tokenManager: TokenManager
) : AuthRepository {

    override suspend fun login(email: String, password: String): Result<Unit> = runCatching {
        val response = authApiService.login(LoginRequest(email, password))
        if (response.isSuccessful && response.body() != null) {
            tokenManager.saveToken(response.body()!!.token)
        } else {
            throw Exception("Login failed: ${response.code()} - ${response.errorBody()?.string()}")
        }
    }

    override suspend fun register(email: String, password: String, fullName: String): Result<Unit> = runCatching {
        val response = authApiService.register(RegisterRequest(email, password, fullName))
        if (response.isSuccessful && response.body() != null) {
            tokenManager.saveToken(response.body()!!.token)
        } else {
            throw Exception("Registration failed: ${response.code()} - ${response.errorBody()?.string()}")
        }
    }

    override suspend fun logout(): Result<Unit> = runCatching {
        tokenManager.clearToken()
    }
}