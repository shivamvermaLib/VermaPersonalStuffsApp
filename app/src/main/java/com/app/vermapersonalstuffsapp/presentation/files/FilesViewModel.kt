package com.app.vermapersonalstuffsapp.presentation.files

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.vermapersonalstuffsapp.data.local.HttpCacheManager
import com.app.vermapersonalstuffsapp.domain.repository.AuthRepository
import com.app.vermapersonalstuffsapp.domain.usecase.GetFilesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FilesViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val getFilesUseCase: GetFilesUseCase,
    private val httpCacheManager: HttpCacheManager,
) : ViewModel() {

    private val _uiState = MutableStateFlow(FilesUiState())
    val uiState: StateFlow<FilesUiState> = _uiState.asStateFlow()

    val tokenFlow: StateFlow<String?> = authRepository.tokenFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    init {
        viewModelScope.launch {
            authRepository.tokenFlow.collect { token ->
                _uiState.value = _uiState.value.copy(isAuthenticated = !token.isNullOrBlank())
            }
        }
    }

    fun authenticate(deviceId: String, clientSecret: String, password: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)
            runCatching {
                authRepository.authenticate(
                    deviceId = deviceId,
                    clientSecret = clientSecret,
                    password = password,
                )
            }.onFailure { t ->
                _uiState.value = _uiState.value.copy(errorMessage = t.message ?: "Authentication failed")
            }
            _uiState.value = _uiState.value.copy(isLoading = false)
        }
    }

    fun loadFiles(
        search: String?,
        sortBy: String?,
        sortOrder: String?,
        limit: Int?,
        offset: Int?,
    ) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)
            runCatching {
                getFilesUseCase(
                    search = search,
                    sortBy = sortBy,
                    sortOrder = sortOrder,
                    limit = limit,
                    offset = offset,
                )
            }.onSuccess { page ->
                _uiState.value = _uiState.value.copy(
                    files = page.files,
                    count = page.count,
                )
            }.onFailure { t ->
                _uiState.value = _uiState.value.copy(errorMessage = t.message ?: "Failed to load files")
            }
            _uiState.value = _uiState.value.copy(isLoading = false)
        }
    }

    fun revoke() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)
            runCatching { authRepository.revoke() }
                .onFailure { t ->
                    _uiState.value = _uiState.value.copy(errorMessage = t.message ?: "Revoke failed")
                }
            _uiState.value = _uiState.value.copy(isLoading = false)
        }
    }

    fun clearHttpCache() {
        httpCacheManager.clear()
    }
}
