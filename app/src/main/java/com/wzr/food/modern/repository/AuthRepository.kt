package com.wzr.food.modern.repository

import com.wzr.food.modern.network.ApiService
import com.wzr.food.modern.network.TokenStore
import com.wzr.food.modern.network.model.LoginRequest
import com.wzr.food.modern.network.model.LoginVO
import com.wzr.food.modern.network.model.RegisterRequest
import com.wzr.food.modern.network.model.UserVO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

/** 认证仓库：唯一的 token 出入口，UI 层不直接接触 Retrofit。 */
@Singleton
class AuthRepository @Inject constructor(
    private val api: ApiService,
    private val tokenStore: TokenStore
) {

    suspend fun register(username: String, password: String, nickname: String? = null): Result<Unit> =
        safeCall {
            val resp = api.register(RegisterRequest(username, password, nickname))
            check(resp.isSuccess) { resp.message }
        }

    suspend fun login(username: String, password: String): Result<LoginVO> = safeCall {
        val resp = api.login(LoginRequest(username, password))
        check(resp.isSuccess && resp.data != null) { resp.message }
        val vo = resp.data
        tokenStore.save(vo.token)
        vo
    }

    suspend fun logout() {
        runCatching { api.logout() }
        tokenStore.clear()
    }

    suspend fun me(): Result<UserVO> = safeCall {
        val resp = api.me()
        check(resp.isSuccess && resp.data != null) { resp.message }
        resp.data
    }

    suspend fun currentToken(): String? = tokenStore.tokenFlow.firstOrNull()

    fun isLoggedIn(): Flow<Boolean> = tokenStore.tokenFlow.map { !it.isNullOrBlank() }

    private inline fun <T> safeCall(block: () -> T): Result<T> =
        try {
            Result.success(block())
        } catch (e: Exception) {
            Result.failure(e)
        }
}
