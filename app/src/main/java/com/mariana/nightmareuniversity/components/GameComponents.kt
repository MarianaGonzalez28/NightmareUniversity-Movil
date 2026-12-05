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

fun Int.formatoPuntos(): String = toString().padStart(4, '0')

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

@Composable
fun GameTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier.fillMaxWidth(),
    isPassword: Boolean = false,
    keyboardType: KeyboardType = KeyboardType.Text
) {
    var visible by remember { mutableStateOf(false) }

    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        modifier = modifier,
        singleLine = true,
        shape = RoundedCornerShape(10.dp),
        visualTransformation = if (isPassword && !visible) PasswordVisualTransformation() else VisualTransformation.None,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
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

@Composable
fun LogoPlaceholder(modifier: Modifier = Modifier) {
    Image(
        painter = painterResource(R.drawable.logo),
        contentDescription = "Logo de Nightmare University",
        modifier = modifier.size(80.dp)
    )
}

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