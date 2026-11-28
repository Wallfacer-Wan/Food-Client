package com.wzr.food.modern.network.model

/** 注册请求，字段与后端 RegisterRequest 对齐。 */
data class RegisterRequest(
    val username: String,
    val password: String,
    val nickname: String? = null
)

/** 登录请求，字段与后端 LoginRequest 对齐。 */
data class LoginRequest(
    val username: String,
    val password: String
)

/** 登录返回：JWT + 脱敏用户信息。 */
data class LoginVO(
    val token: String,
    val user: UserVO
)

/** 脱敏用户，不含 password。 */
data class UserVO(
    val id: Long,
    val username: String,
    val nickname: String?,
    val image: String?,
    val fan: Int,
    val attention: Int,
    val createTime: String?
)
