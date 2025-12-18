package com.app.vermapersonalstuffsapp.data.local

import java.io.File
import javax.inject.Inject

class HttpCacheManager @Inject constructor(
    private val httpCacheDir: File,
) {

    fun clear() {
        httpCacheDir.deleteRecursively()
        httpCacheDir.mkdirs()
    }
}
