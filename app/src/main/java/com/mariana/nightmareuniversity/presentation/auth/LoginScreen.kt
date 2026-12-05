package com.mariana.nightmareuniversity.presentation.auth

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.mariana.nightmareuniversity.components.GameButton
import com.mariana.nightmareuniversity.components.GameTextField
import com.mariana.nightmareuniversity.components.LogoPlaceholder
import com.mariana.nightmareuniversity.data.UserSession
import com.mariana.nightmareuniversity.navigation.AppScreen
import com.mariana.nightmareuniversity.ui.theme.Acento
import com.mariana.nightmareuniversity.ui.theme.AzulClaro

@Composable
fun LoginScreen(
    navController: NavHostController,
    loginViewModel: LoginViewModel = viewModel()
) {
    val uiState by loginViewModel.uiState.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp)
            .padding(top = 48.dp, bottom = 32.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        LogoPlaceholder(Modifier.align(Alignment.CenterHorizontally))
        Text(
            "Iniciar sesión",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
        GameTextField(
            value = uiState.email,
            onValueChange = { loginViewModel.onEmailChange(it) },
            label = "Correo electrónico",
            keyboardType = KeyboardType.Email
        )
        GameTextField(
            value = uiState.password,
            onValueChange = { loginViewModel.onPasswordChange(it) },
            label = "Contraseña",
            isPassword = true,
            keyboardType = KeyboardType.Password
        )
        TextButton(onClick = { /* TODO recuperar contraseña */ }) {
            Text("¿Olvidaste tu contraseña?", color = AzulClaro, fontWeight = FontWeight.SemiBold)
        }
        GameButton(
            text = "Entrar",
            enabled = uiState.isLoginEnable,
            onClick = {
                loginViewModel.login(onSuccess = {
                    UserSession.iniciar(uiState.email.substringBefore("@"))
                    navController.navigate(AppScreen.Inicio.route) {
                        popUpTo(AppScreen.Login.route) { inclusive = true }
                    }
                })
            }
        )
        uiState.statusMessage?.let { mensaje ->
            Text(
                text = mensaje,
                color = if (uiState.isSuccess) Acento else MaterialTheme.colorScheme.error
            )
        }
        Spacer(Modifier.weight(1f))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("¿No tienes cuenta?", fontSize = 14.sp)
            TextButton(onClick = { navController.navigate(AppScreen.Register.route) }) {                Text("Regístrate", color = AzulClaro, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}