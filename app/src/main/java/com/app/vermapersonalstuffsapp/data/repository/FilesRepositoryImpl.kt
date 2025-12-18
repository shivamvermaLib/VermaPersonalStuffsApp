package com.app.vermapersonalstuffsapp.data.repository

import com.app.vermapersonalstuffsapp.data.local.AuthTokenStore
import com.app.vermapersonalstuffsapp.data.mapper.toDomain
import com.app.vermapersonalstuffsapp.data.remote.FileUploadApiService
import com.app.vermapersonalstuffsapp.domain.model.FilesPage
import com.app.vermapersonalstuffsapp.domain.repository.FilesRepository
import kotlinx.coroutines.flow.first
import javax.inject.Inject

class FilesRepositoryImpl @Inject constructor(
    private val api: FileUploadApiService,
    private val tokenStore: AuthTokenStore,
) : FilesRepository {

    override suspend fun getFiles(
        search: String?,
        sortBy: String?,
        sortOrder: String?,
        limit: Int?,
        offset: Int?,
    ): FilesPage {
        val token = tokenStore.tokenFlow.first()
            ?: throw IllegalStateException("Not authenticated. Call auth first.")

        val dto = api.getFiles(
            token = token,
            search = search,
            sortBy = sortBy,
            sortOrder = sortOrder,
            limit = limit,
            offset = offset,
        )

        return FilesPage(
            files = dto.files.map { it.toDomain() }.filter { it.id.isNotBlank() },
            count = dto.count ?: dto.files.size,
            totalCount = dto.totalCount,
            limit = dto.limit,
            offset = dto.offset,
            hasMore = dto.hasMore,
        )
    }
}
