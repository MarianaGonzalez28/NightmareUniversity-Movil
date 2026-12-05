// GameComponents.kt
// Componentes reutilizables con el estilo del juego (botones, campos de texto, tarjetas,
// barras superior e inferior, avatar, fila de jugador, logo e ilustración).
// Todas las pantallas los usan para mantener el mismo diseño.

package com.mariana.nightmareuniversity.components

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mariana.nightmareuniversity.ui.theme.*
import androidx.annotation.DrawableRes
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.mariana.nightmareuniversity.R
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

/**
 * Convierte un número a texto de 4 dígitos, rellenando con ceros a la izquierda.
 * Ejemplo: 85 se muestra como "0085".
 */
fun Int.formatoPuntos(): String = toString().padStart(4, '0')

/**
 * Botón principal del juego.
 *
 * @param text texto que se muestra dentro del botón
 * @param onClick acción que se ejecuta al tocarlo
 * @param modifier ajustes de tamaño y posición (por defecto ocupa todo el ancho)
 * @param enabled si es false, el botón se ve apagado y no responde
 * @param outlined si es true se ve como botón secundario (fondo oscuro y borde azul)
 */
@Composable
fun GameButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier.fillMaxWidth(),
    enabled: Boolean = true,
    outlined: Boolean = false
) {
    Button(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier.heightIn(min = 48.dp),
        shape = RoundedCornerShape(10.dp),
        border = BorderStroke(2.dp, if (outlined) AzulFrio else Primario),
        colors = ButtonDefaults.buttonColors(
            containerColor = if (outlined) Superficie else Primario,
            contentColor = if (outlined) AzulClaro else Color.White,
            disabledContainerColor = Superficie,
            disabledContentColor = Texto.copy(alpha = 0.4f)
        )
    ) {
        Text(text, fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
    }
}

/**
 * Campo de texto con el estilo del juego.
 * Si isPassword es true oculta lo escrito y muestra un ojito para verlo u ocultarlo.
 *
 * @param value texto actual del campo
 * @param onValueChange se ejecuta cada vez que el usuario escribe
 * @param label etiqueta que se muestra sobre el campo
 * @param isPassword indica si el campo es de contraseña
 * @param keyboardType tipo de teclado (texto, correo, contraseña)
 */
@Composable
fun GameTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier.fillMaxWidth(),
    isPassword: Boolean = false,
    keyboardType: KeyboardType = KeyboardType.Text
) {
    // Guarda si la contraseña se está mostrando; remember conserva el valor mientras la pantalla se redibuja
    var visible by remember { mutableStateOf(false) }

    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        modifier = modifier,
        singleLine = true,
        shape = RoundedCornerShape(10.dp),
        // Oculta lo escrito con puntos solo si es contraseña y el ojito no está activado
        visualTransformation = if (isPassword && !visible) PasswordVisualTransformation() else VisualTransformation.None,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        // El ojito aparece únicamente en los campos de contraseña
        trailingIcon = if (isPassword) {
            {
                IconButton(onClick = { visible = !visible }) {
                    Icon(
                        imageVector = if (visible) Icons.Filled.VisibilityOff else Icons.Filled.Visibility,
                        contentDescription = if (visible) "Ocultar contraseña" else "Mostrar contraseña",
                        tint = AzulClaro
                    )
                }
            }
        } else null,
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = AzulFrio,
            unfocusedBorderColor = Borde,
            focusedContainerColor = Superficie,
            unfocusedContainerColor = Superficie,
            focusedLabelColor = AzulClaro,
            cursorColor = AzulClaro
        )
    )
}

/**
 * Contenedor básico con fondo oscuro, esquinas redondeadas y borde de color.
 * Es la base de las tarjetas y de las filas del ranking.
 */
@Composable
fun GameSurface(
    modifier: Modifier = Modifier,
    borderColor: Color = Borde,
    borderWidth: Dp = 2.dp,
    content: @Composable () -> Unit
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(10.dp),
        color = Superficie,
        border = BorderStroke(borderWidth, borderColor),
        content = content
    )
}

/** Tarjeta que acomoda su contenido en columna, con espacio interno y entre elementos. */
@Composable
fun GameCard(modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit) {
    GameSurface(modifier) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            content = content
        )
    }
}

/** Título pequeño de sección, siempre en mayúsculas y color azul claro. */
@Composable
fun SectionTitle(text: String) {
    Text(
        text = text.uppercase(),
        color = AzulClaro,
        fontSize = 13.sp,
        fontWeight = FontWeight.Bold,
        letterSpacing = 0.8.sp
    )
}

/**
 * Barra superior de cada pantalla, con el título y una línea inferior.
 *
 * @param title título que se muestra
 * @param conLogo si es true, muestra el logo a la izquierda del título
 */
@Composable
fun GameTopBar(title: String, conLogo: Boolean = false) {
    Column {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp)
                .background(Superficie)
                .padding(horizontal = 20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // El logo es opcional: solo se muestra en las pantallas que lo piden
            if (conLogo) {
                Image(
                    painter = painterResource(R.drawable.logo),
                    contentDescription = "Logo de Nightmare University",
                    modifier = Modifier.size(44.dp)
                )
                Spacer(Modifier.width(12.dp))
            }
            Text(title, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        }
        Box(Modifier.fillMaxWidth().height(2.dp).background(Borde))
    }
}

/**
 * Barra de navegación inferior hecha a mano.
 *
 * @param items lista de pares (ruta, texto) de cada pestaña
 * @param currentRoute ruta de la pantalla actual, para resaltar su pestaña
 * @param onSelect se ejecuta con la ruta de la pestaña que se toca
 */
@Composable
fun GameBottomBar(
    items: List<Pair<String, String>>,
    currentRoute: String?,
    onSelect: (String) -> Unit
) {
    Column(Modifier.background(Superficie).navigationBarsPadding()) {
        Box(Modifier.fillMaxWidth().height(2.dp).background(Borde))
        Row(Modifier.fillMaxWidth().height(64.dp)) {
            items.forEach { (route, label) ->
                // La pestaña activa se pinta con el color primario
                val selected = route == currentRoute
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .background(if (selected) Primario else Superficie)
                        .clickable { onSelect(route) },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = label,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = if (selected) Color.White else Texto
                    )
                }
            }
        }
    }
}

/**
 * Botones para elegir entre los niveles (Nivel 1 / Nivel 2).
 * El botón del nivel seleccionado se ve relleno y los demás con borde.
 *
 * @param options textos de los botones
 * @param selected posición del nivel seleccionado (0 = primero)
 * @param onSelect se ejecuta con la posición del botón tocado
 */
@Composable
fun LevelTabs(options: List<String>, selected: Int, onSelect: (Int) -> Unit) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        options.forEachIndexed { i, label ->
            GameButton(
                text = label,
                onClick = { onSelect(i) },
                modifier = Modifier.weight(1f),
                outlined = i != selected
            )
        }
    }
}

/**
 * Imagen circular de perfil, usada en el ranking, el podio y el perfil.
 *
 * @param size diámetro del círculo
 * @param imagen imagen de res/drawable (por defecto avatar_default)
 */
@Composable
fun Avatar(size: Dp, @DrawableRes imagen: Int = R.drawable.avatar_default) {
    Image(
        painter = painterResource(imagen),
        contentDescription = "Avatar",
        contentScale = ContentScale.Crop,
        modifier = Modifier
            .size(size)
            .clip(CircleShape)
            .border(2.dp, Acento, CircleShape)
    )
}

/**
 * Fila del ranking con posición, avatar, nombre y puntaje.
 *
 * @param position número de lugar en el ranking
 * @param name nombre del jugador
 * @param score puntaje general (Nivel 1 + Nivel 2)
 * @param highlight resalta la fila con borde más grueso (ya no se usa; antes servía para "Tu posición")
 */
@Composable
fun PlayerRow(position: Int, name: String, score: Int, highlight: Boolean = false) {
    GameSurface(
        modifier = Modifier.fillMaxWidth().height(if (highlight) 52.dp else 48.dp),
        borderColor = if (highlight) Acento else Borde,
        borderWidth = if (highlight) 3.dp else 2.dp
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("$position", fontWeight = FontWeight.Bold, fontSize = 15.sp, modifier = Modifier.widthIn(min = 20.dp))
            Avatar(28.dp)
            Text(name, fontSize = 15.sp, modifier = Modifier.weight(1f))
            Text(score.formatoPuntos(), fontWeight = FontWeight.Bold, fontSize = 15.sp)
        }
    }
}

/**
 * Logo de Nightmare University (res/drawable/logo).
 * Se usa en las pantallas de Login y Registro.
 */
@Composable
fun LogoPlaceholder(modifier: Modifier = Modifier) {
    Image(
        painter = painterResource(R.drawable.logo),
        contentDescription = "Logo de Nightmare University",
        modifier = modifier.size(80.dp)
    )
}

/** Imagen grande de portada de la pantalla de Inicio (res/drawable/fondo_n1). */
@Composable
fun HeroIllustration(modifier: Modifier = Modifier) {
    val forma = RoundedCornerShape(8.dp)
    Image(
        painter = painterResource(R.drawable.fondo_n1),
        contentDescription = "Portada del juego",
        contentScale = ContentScale.Crop,
        modifier = modifier
            .fillMaxWidth()
            .height(180.dp)
            .clip(forma)
            .border(2.dp, Borde, forma)
    )
}