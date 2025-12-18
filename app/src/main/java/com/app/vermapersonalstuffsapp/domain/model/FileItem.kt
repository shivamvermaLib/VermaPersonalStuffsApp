package com.app.vermapersonalstuffsapp.domain.model

data class FileItem(
    val id: String,
    val name: String,
    val originalName: String?,
    val fileType: String?,
    val mimeType: String?,
    val fileSize: Long?,
    val createdAt: String?,
    val processingStatus: String?,
)
