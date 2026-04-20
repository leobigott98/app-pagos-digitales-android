package com.leobigott.pagosdigital.core.storage

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore by preferencesDataStore(name = "session_store")

@Singleton
class SessionStorage @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val authTokenKey = stringPreferencesKey("auth_token")

    val authTokenFlow: Flow<String?> = context.dataStore.data.map { prefs ->
        prefs[authTokenKey]
    }

    suspend fun saveToken(token: String) {
        context.dataStore.edit { prefs ->
            prefs[authTokenKey] = token
        }
    }

    suspend fun clearToken() {
        context.dataStore.edit { prefs ->
            prefs.remove(authTokenKey)
        }
    }
}
