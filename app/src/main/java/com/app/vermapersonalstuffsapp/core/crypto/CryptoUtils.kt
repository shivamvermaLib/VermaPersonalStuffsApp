package com.app.vermapersonalstuffsapp.core.crypto

import java.security.MessageDigest

object CryptoUtils {

    fun sha256Hex(input: String): String {
        val bytes = MessageDigest.getInstance("SHA-256").digest(input.toByteArray(Charsets.UTF_8))
        return bytes.joinToString(separator = "") { b -> "%02x".format(b) }
    }
}
