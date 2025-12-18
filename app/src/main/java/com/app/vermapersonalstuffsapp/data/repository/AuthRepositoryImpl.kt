package com.app.vermapersonalstuffsapp.data.repository

import com.app.vermapersonalstuffsapp.core.crypto.CryptoUtils
import com.app.vermapersonalstuffsapp.data.local.AuthTokenStore
import com.app.vermapersonalstuffsapp.data.remote.FileUploadApiService
import com.app.vermapersonalstuffsapp.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val api: FileUploadApiService,
    private val tokenStore: AuthTokenStore,
) : AuthRepository {

    override val tokenFlow: Flow<String?> = tokenStore.tokenFlow

    override suspend fun authenticate(deviceId: String, clientSecret: String, password: String) {
        val challenge = api.authChallenge(deviceId = deviceId).challenge
        val responseHash = CryptoUtils.sha256Hex(deviceId + clientSecret + password + challenge)
        val token = api.authVerify(deviceId = deviceId, responseHash = responseHash).token
        tokenStore.setToken(token)
    }

    override suspend fun revoke() {
        val token = tokenStore.tokenFlow.first()
        if (!token.isNullOrBlank()) {
            api.authRevoke(token)
        }
        tokenStore.setToken(null)
    }
}
