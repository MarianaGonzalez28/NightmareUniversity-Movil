package com.mariana.nightmareuniversity.presentation.auth

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class LoginUiState(
    val email: String = "",
    val password: String = "",
    val statusMessage: String? = null,
    val isSuccess: Boolean = false
) {
    val isLoginEnable: Boolean
        get() = email.contains("@") && password.length >= 6
}

class LoginViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    fun onEmailChange(email: String) {
        _uiState.update { it.copy(email = email, statusMessage = null) }
    }

    fun onPasswordChange(password: String) {
        _uiState.update { it.copy(password = password, statusMessage = null) }
    }

    fun login(onSuccess: () -> Unit) {
        // TODO: validar contra la base de datos / API
        _uiState.update { it.copy(statusMessage = "Bienvenido", isSuccess = true) }
        onSuccess()
    }
}