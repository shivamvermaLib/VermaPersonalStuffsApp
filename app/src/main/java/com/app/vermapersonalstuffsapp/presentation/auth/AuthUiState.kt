package com.app.vermapersonalstuffsapp.presentation.auth

data class AuthState(
    val deviceId: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
)

sealed interface AuthIntent {
    data class PasswordChanged(val value: String) : AuthIntent
    data object Submit : AuthIntent
}

sealed interface AuthEffect {
    data object NavigateHome : AuthEffect
}
