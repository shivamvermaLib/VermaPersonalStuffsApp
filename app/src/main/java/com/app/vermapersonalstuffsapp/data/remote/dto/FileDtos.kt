package com.app.vermapersonalstuffsapp.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class FileDto(
    val id: String? = null,
    val name: String? = null,
    val originalName: String? = null,
    val filePath: String? = null,
    val fileSize: Long? = null,
    val fileType: String? = null,
    val mimeType: String? = null,
    val createdAt: String? = null,
    val updatedAt: String? = null,
    val processingStatus: String? = null,
)

@Serializable
data class FilesListResponseDto(
    val files: List<FileDto> = emptyList(),
    val count: Int? = null,
    val totalCount: Int? = null,
    val limit: Int? = null,
    val offset: Int? = null,
    val hasMore: Boolean? = null,
)
