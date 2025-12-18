package com.app.vermapersonalstuffsapp.presentation.auth

import android.annotation.SuppressLint
import android.provider.Settings
import androidx.lifecycle.viewModelScope
import com.app.vermapersonalstuffsapp.core.mvi.MviViewModel
import com.app.vermapersonalstuffsapp.BuildConfig
import com.app.vermapersonalstuffsapp.domain.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    @ApplicationContext private val appContext: android.content.Context,
    private val authRepository: AuthRepository,
) : MviViewModel<AuthState, AuthIntent, AuthEffect>(AuthState()) {

    @SuppressLint("HardwareIds")
    private val deviceId: String = Settings.Secure.getString(
        appContext.contentResolver,
        Settings.Secure.ANDROID_ID,
    ) ?: ""

    val tokenFlow: StateFlow<String?> = authRepository.tokenFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    init {
        setState { it.copy(deviceId = deviceId) }

        viewModelScope.launch {
            tokenFlow.collect { token ->
                if (!token.isNullOrBlank()) {
                    tryEmitEffect(AuthEffect.NavigateHome)
                }
            }
        }
    }

    override suspend fun handleIntent(intent: AuthIntent) {
        when (intent) {
            is AuthIntent.PasswordChanged -> {
                setState { it.copy(password = intent.value, errorMessage = null) }
            }

            AuthIntent.Submit -> {
                val password = state.value.password
                if (password.isBlank()) {
                    setState { it.copy(errorMessage = "Password required") }
                    return
                }

                val clientSecret = BuildConfig.CLIENT_SECRET
                if (clientSecret.isBlank()) {
                    setState { it.copy(errorMessage = "CLIENT_SECRET not set in BuildConfig") }
                    return
                }

                setState { it.copy(isLoading = true, errorMessage = null) }

                runCatching {
                    authRepository.authenticate(
                        deviceId = deviceId,
                        clientSecret = clientSecret,
                        password = password,
                    )
                }.onFailure { t ->
                    setState { it.copy(errorMessage = t.message ?: "Authentication failed") }
                }

                setState { it.copy(isLoading = false) }
            }
        }
    }
}
