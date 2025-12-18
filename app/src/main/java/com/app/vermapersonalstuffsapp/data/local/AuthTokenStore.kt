package com.app.vermapersonalstuffsapp.data.local

import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

private val Context.dataStore by preferencesDataStore(name = "auth_prefs")

class AuthTokenStore @Inject constructor(
    @ApplicationContext private val context: Context,
    private val cryptoManager: CryptoManager,
) {

    private object Keys {
        val token = stringPreferencesKey("token")
    }

    val tokenFlow: Flow<String?> = context.dataStore.data.map { prefs: Preferences ->
        val value = prefs[Keys.token] ?: return@map null
        cryptoManager.decryptIfNeeded(value)
    }

    suspend fun setToken(token: String?) {
        context.dataStore.edit { prefs ->
            if (token.isNullOrBlank()) {
                prefs.remove(Keys.token)
            } else {
                prefs[Keys.token] = cryptoManager.encrypt(token)
            }
        }
    }
}
