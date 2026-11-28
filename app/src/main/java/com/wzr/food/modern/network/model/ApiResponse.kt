package com.wzr.food.modern.network.model

/**
 * 对应后端 RespBean 统一响应。
 */
data class ApiResponse<T>(
    val code: Int = 0,
    val message: String = "",
    val data: T? = null
) {
    val isSuccess: Boolean get() = code == 200
}
