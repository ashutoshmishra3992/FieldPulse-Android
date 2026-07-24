package com.appsnweb.fieldpulse.android.feature.auth.data.api

import com.google.gson.annotations.SerializedName

data class LoginRequest(
    @SerializedName("email") val email: String,
    @SerializedName("password") val password: String
)

data class RegisterRequest(
    @SerializedName("email") val email: String,
    @SerializedName("password") val password: String,
    @SerializedName("fullName") val fullName: String
)

data class AuthResponse(
    @SerializedName("token") val token: String,
    @SerializedName("email") val email: String
)