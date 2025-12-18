package com.app.vermapersonalstuffsapp.presentation.files

import com.app.vermapersonalstuffsapp.domain.model.FileItem

data class FilesUiState(
    val isLoading: Boolean = false,
    val isAuthenticated: Boolean = false,
    val errorMessage: String? = null,
    val files: List<FileItem> = emptyList(),
    val count: Int = 0,
)
