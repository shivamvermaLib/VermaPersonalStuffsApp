package com.app.vermapersonalstuffsapp.domain.repository

import com.app.vermapersonalstuffsapp.domain.model.FilesPage

interface FilesRepository {
    suspend fun getFiles(
        search: String? = null,
        sortBy: String? = null,
        sortOrder: String? = null,
        limit: Int? = null,
        offset: Int? = null,
    ): FilesPage
}
