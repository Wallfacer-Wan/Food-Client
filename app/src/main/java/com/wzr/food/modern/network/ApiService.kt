package com.wzr.food.modern.network

import com.wzr.food.modern.network.model.ApiResponse
import com.wzr.food.modern.network.model.LoginRequest
import com.wzr.food.modern.network.model.LoginVO
import com.wzr.food.modern.network.model.RegisterRequest
import com.wzr.food.modern.network.model.UserVO
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

/**
 * 认证接口。BASE_URL 由 buildConfigField 注入，已含 /food context-path，
 * 这里只写相对路径，避免 context-path 在两处重复配置。
 */
interface ApiService {

    @POST("api/auth/register")
    suspend fun register(@Body request: RegisterRequest): ApiResponse<Unit>

    @POST("api/auth/login")
    suspend fun login(@Body request: LoginRequest): ApiResponse<LoginVO>

    @GET("api/auth/me")
    suspend fun me(): ApiResponse<UserVO>

    @POST("api/auth/logout")
    suspend fun logout(): ApiResponse<Unit>
}
