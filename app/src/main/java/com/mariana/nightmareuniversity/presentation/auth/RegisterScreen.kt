package com.mariana.nightmareuniversity.presentation.auth

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.mariana.nightmareuniversity.components.GameButton
import com.mariana.nightmareuniversity.components.GameTextField
import com.mariana.nightmareuniversity.components.LogoPlaceholder
import com.mariana.nightmareuniversity.data.UserSession
import com.mariana.nightmareuniversity.navigation.AppScreen
import com.mariana.nightmareuniversity.ui.theme.AzulClaro

@Composable
fun RegisterScreen(navController: NavHostController) {
    var usuario by rememberSaveable { mutableStateOf("") }
    var correo by rememberSaveable { mutableStateOf("") }
    var contrasena by rememberSaveable { mutableStateOf("") }
    var confirmar by rememberSaveable { mutableStateOf("") }

    val coinciden = contrasena == confirmar
    val habilitado = usuario.isNotBlank() && correo.isNotBlank() &&
            contrasena.length >= 6 && coinciden

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp)
            .padding(top = 48.dp, bottom = 32.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        LogoPlaceholder(Modifier.align(Alignment.CenterHorizontally))
        Text(
            "Crear cuenta",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
        GameTextField(usuario, { usuario = it }, "Nombre de usuario")
        GameTextField(correo, { correo = it }, "Correo electrónico", keyboardType = KeyboardType.Email)
        GameTextField(contrasena, { contrasena = it }, "Contraseña", isPassword = true, keyboardType = KeyboardType.Password)
        GameTextField(confirmar, { confirmar = it }, "Confirmar contraseña", isPassword = true, keyboardType = KeyboardType.Password)

        if (confirmar.isNotEmpty() && !coinciden) {
            Text("Las contraseñas no coinciden", color = MaterialTheme.colorScheme.error, fontSize = 13.sp)
        }

        GameButton(
            text = "Registrarme",
            enabled = habilitado,
            onClick = {
                UserSession.iniciar(usuario)
                navController.navigate(AppScreen.Inicio.route) {
                    popUpTo(AppScreen.Login.route) { inclusive = true }
                }
            }
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("¿Ya tienes cuenta?", fontSize = 14.sp)
            TextButton(onClick = { navController.popBackStack() }) {
                Text("Inicia sesión", color = AzulClaro, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}