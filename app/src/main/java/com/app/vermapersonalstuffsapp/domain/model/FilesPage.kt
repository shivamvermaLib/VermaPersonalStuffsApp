package com.app.vermapersonalstuffsapp.domain.model

data class FilesPage(
    val files: List<FileItem>,
    val count: Int,
    val totalCount: Int?,
    val limit: Int?,
    val offset: Int?,
    val hasMore: Boolean?,
)
