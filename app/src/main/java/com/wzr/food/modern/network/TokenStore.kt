package com.wzr.food.modern.network

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.tokenDataStore: DataStore<Preferences> by preferencesDataStore(name = "food_auth")

/** JWT 持久化：DataStore 替代旧版 PersistentCookieJar，token 不写入明文日志。 */
@Singleton
class TokenStore @Inject constructor(@ApplicationContext private val context: Context) {

    private val tokenKey = stringPreferencesKey("jwt_token")

    val tokenFlow: Flow<String?> = context.tokenDataStore.data.map { it[tokenKey] }

    suspend fun save(token: String) {
        context.tokenDataStore.edit { it[tokenKey] = token }
    }

    suspend fun clear() {
        context.tokenDataStore.edit { it.remove(tokenKey) }
    }
}
