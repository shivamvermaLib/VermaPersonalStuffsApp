package com.app.vermapersonalstuffsapp.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class AuthChallengeRequestDto(
    val deviceId: String,
)

@Serializable
data class AuthChallengeResponseDto(
    val deviceId: String? = null,
    val challenge: String,
    val expiresAt: Long? = null,
)

@Serializable
data class AuthVerifyRequestDto(
    val deviceId: String,
    val responseHash: String,
)

@Serializable
data class AuthVerifyResponseDto(
    val token: String,
    val deviceId: String? = null,
    val expiresAt: Long? = null,
)
