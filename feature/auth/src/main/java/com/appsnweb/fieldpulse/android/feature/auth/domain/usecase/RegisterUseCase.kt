package com.appsnweb.fieldpulse.android.feature.auth.domain.usecase

import com.appsnweb.fieldpulse.android.feature.auth.domain.repository.AuthRepository
import javax.inject.Inject

class RegisterUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(email: String, password: String, fullName: String): Result<Unit> {
        if (email.isBlank() || password.isBlank() || fullName.isBlank()) {
            return Result.failure(IllegalArgumentException("All fields are required."))
        }
        return authRepository.register(email.trim(), password, fullName.trim())
    }
}