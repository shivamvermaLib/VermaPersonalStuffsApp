package com.app.vermapersonalstuffsapp.domain.usecase

import com.app.vermapersonalstuffsapp.domain.model.FilesPage
import com.app.vermapersonalstuffsapp.domain.repository.FilesRepository
import javax.inject.Inject

class GetFilesUseCase @Inject constructor(
    private val filesRepository: FilesRepository,
) {
    suspend operator fun invoke(
        search: String? = null,
        sortBy: String? = null,
        sortOrder: String? = null,
        limit: Int? = null,
        offset: Int? = null,
    ): FilesPage {
        return filesRepository.getFiles(
            search = search,
            sortBy = sortBy,
            sortOrder = sortOrder,
            limit = limit,
            offset = offset,
        )
    }
}
