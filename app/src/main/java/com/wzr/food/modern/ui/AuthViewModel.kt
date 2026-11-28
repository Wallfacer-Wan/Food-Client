package com.wzr.food.modern.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.wzr.food.modern.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

/** 最小认证 ViewModel：证明 ApiService → Repository → ViewModel 的 Hilt 依赖图连通。 */
@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _status = MutableStateFlow("未登录")
    val status: StateFlow<String> = _status

    fun login(username: String, password: String) {
        viewModelScope.launch {
            _status.value = "登录中…"
            val result = authRepository.login(username, password)
            _status.value = result.fold(
                onSuccess = { "登录成功：${it.user.nickname ?: it.user.username}" },
                onFailure = { "登录失败：${it.message}" }
            )
        }
    }

    fun logout() {
        viewModelScope.launch {
            authRepository.logout()
            _status.value = "已退出"
        }
    }
}
