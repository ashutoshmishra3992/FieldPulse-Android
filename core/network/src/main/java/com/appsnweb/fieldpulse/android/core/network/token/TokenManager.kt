package com.appsnweb.fieldpulse.android.core.network.token

interface TokenManager {
    suspend fun getToken(): String?
    suspend fun saveToken(token: String)
    suspend fun clearToken()
}