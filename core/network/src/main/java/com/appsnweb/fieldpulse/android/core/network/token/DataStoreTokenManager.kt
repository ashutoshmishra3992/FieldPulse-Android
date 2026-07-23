package com.appsnweb.fieldpulse.android.core.network.token

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DataStoreTokenManager @Inject constructor(
    private val dataStore: DataStore<Preferences>
) : TokenManager {

    private companion object {
        val KEY_JWT_TOKEN = stringPreferencesKey("jwt_access_token")
    }

    override suspend fun getToken(): String? {
        return dataStore.data
            .map { preferences -> preferences[KEY_JWT_TOKEN] }
            .firstOrNull()
    }

    override suspend fun saveToken(token: String) {
        dataStore.edit { preferences ->
            preferences[KEY_JWT_TOKEN] = token
        }
    }

    override suspend fun clearToken() {
        dataStore.edit { preferences ->
            preferences.remove(KEY_JWT_TOKEN)
        }
    }
}