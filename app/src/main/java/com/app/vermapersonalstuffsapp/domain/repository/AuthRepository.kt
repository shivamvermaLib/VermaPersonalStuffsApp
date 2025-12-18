package com.app.vermapersonalstuffsapp.domain.repository

import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    val tokenFlow: Flow<String?>

    suspend fun authenticate(
        deviceId: String,
        clientSecret: String,
        password: String,
    )

    suspend fun revoke()
}
