package com.appsnweb.fieldpulse.android.feature.auth.domain.repository

interface AuthRepository {
    suspend fun login(email: String, password: String): Result<Unit>
    suspend fun register(email: String, password: String, fullName: String): Result<Unit>
    suspend fun logout(): Result<Unit>
}