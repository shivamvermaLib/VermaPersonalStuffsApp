package com.app.vermapersonalstuffsapp.data.mapper

import com.app.vermapersonalstuffsapp.data.remote.dto.FileDto
import com.app.vermapersonalstuffsapp.domain.model.FileItem

fun FileDto.toDomain(): FileItem {
    return FileItem(
        id = id.orEmpty(),
        name = name ?: originalName.orEmpty(),
        originalName = originalName,
        fileType = fileType,
        mimeType = mimeType,
        fileSize = fileSize,
        createdAt = createdAt,
        processingStatus = processingStatus,
    )
}
