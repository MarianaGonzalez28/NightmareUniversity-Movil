// LoginViewModel.kt
// Estado y lógica de la pantalla de Login (patrón MVVM).

package com.mariana.nightmareuniversity.presentation.auth

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * Estado de la pantalla de Login.
 *
 * @property email correo escrito
 * @property password contraseña escrita
 * @property statusMessage mensaje para mostrar (null si no hay)
 * @property isSuccess true si el mensaje es de éxito
 */
data class LoginUiState(
    val email: String = "",
    val password: String = "",
    val statusMessage: String? = null,
    val isSuccess: Boolean = false
) {
    // Validación sencilla: el correo debe contener @ y la contraseña tener 6 o más caracteres
    val isLoginEnable: Boolean
        get() = email.contains("@") && password.length >= 6
}

/** ViewModel: guarda el estado de la pantalla y lo conserva aunque se gire el celular. */
class LoginViewModel : ViewModel() {
    // _uiState es privado y modificable: solo el ViewModel puede cambiarlo
    private val _uiState = MutableStateFlow(LoginUiState())
    // uiState es la versión de solo lectura que observa la pantalla
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    /** Actualiza el correo y borra el mensaje anterior. */
    fun onEmailChange(email: String) {
        _uiState.update { it.copy(email = email, statusMessage = null) }
    }

    /** Actualiza la contraseña y borra el mensaje anterior. */
    fun onPasswordChange(password: String) {
        _uiState.update { it.copy(password = password, statusMessage = null) }
    }

    /**
     * Simula el inicio de sesión: siempre es exitoso.
     * Pendiente: validar con la base de datos.
     *
     * @param onSuccess se ejecuta cuando el inicio de sesión fue correcto
     */
    fun login(onSuccess: () -> Unit) {
        // TODO: validar contra la base de datos / API
        _uiState.update { it.copy(statusMessage = "Bienvenido", isSuccess = true) }
        onSuccess()
    }
}