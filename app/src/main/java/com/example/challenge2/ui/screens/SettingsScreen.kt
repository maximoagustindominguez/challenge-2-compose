package com.example.challenge2.ui.screens // Ajustá a tu package

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.challenge2.R // Ajustá a tu package

// Colores del Figma
val SettingsGrayText = Color(0xFFADADAD)
val SettingsBorder = Color(0xFFCACACA)
val SettingsArrowIcon = Color(0xFF4B4B4B)

// Fuente Rubik (400)
val RubikFontFamily = FontFamily(
    Font(R.font.rubik_regular, FontWeight.Normal)
)

@Composable
fun SettingsScreen(innerPadding: PaddingValues) {
    var pushNotifications by remember { mutableStateOf(true) }
    var darkMode by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
    ) {
        Spacer(modifier = Modifier.height(24.dp))

        // --- SECCIÓN 1: Account Settings ---
        // Usamos el componente inteligente con los colores grises del título
        SettingsClickableRow(
            text = "Account Settings",
            textColor = SettingsGrayText // ¡Corregido! Ahora tiene flecha y color gris
        )

        Spacer(modifier = Modifier.height(16.dp))

        SettingsClickableRow(text = "Edit profile")
        SettingsClickableRow(text = "Change password")
        SettingsToggleRow(text = "Push notifications", isChecked = pushNotifications) { pushNotifications = it }
        SettingsToggleRow(text = "Dark mode", isChecked = darkMode) { darkMode = it }

        Spacer(modifier = Modifier.height(24.dp))

        HorizontalDivider(
            modifier = Modifier.padding(horizontal = 16.dp),
            thickness = 0.5.dp,
            color = SettingsBorder
        )

        Spacer(modifier = Modifier.height(24.dp))

        // --- SECCIÓN 2: More ---
        // Usamos el mismo componente inteligente acá
        SettingsClickableRow(
            text = "More",
            textColor = SettingsGrayText // ¡Corregido! Tiene flecha y color gris como pidió el Figma
        )

        Spacer(modifier = Modifier.height(16.dp))

        SettingsClickableRow(text = "About us")
        SettingsClickableRow(text = "Privacy policy")
        SettingsClickableRow(text = "Terms and conditions", showArrow = false)
    }
}

// --- SUB-COMPONENTES REUTILIZABLES INTELIGENTES ---

@Composable
fun SettingsClickableRow(
    text: String,
    showArrow: Boolean = true,
    textColor: Color = Color.Black, // Valor por defecto
    fontSize: TextUnit = 18.sp // Valor por defecto
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { /* Acción al tocar */ }
            .padding(horizontal = 32.dp, vertical = 14.dp), // Márgenes anchos del Figma
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = text,
            fontSize = fontSize, // Usamos el valor dinámico
            color = textColor, // Usamos el valor dinámico
            fontFamily = RubikFontFamily,
            fontWeight = FontWeight.Normal // 400
        )
        if (showArrow) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = "Ir",
                tint = SettingsArrowIcon // Usamos el color de flecha oscuro que viste en Figma
            )
        }
    }
}

@Composable
fun SettingsToggleRow(text: String, isChecked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 32.dp, vertical = 6.dp), // Menos padding vertical por el switch
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = text,
            fontSize = 18.sp,
            color = Color.Black,
            fontFamily = RubikFontFamily,
            fontWeight = FontWeight.Normal // 400
        )
        Switch(
            checked = isChecked,
            onCheckedChange = onCheckedChange,
            // ¡EL TRUCO NUEVO ACÁ! Esto invierte el botón como un espejo
            modifier = Modifier.scale(scaleX = -1f, scaleY = 1f),
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color.White,
                checkedTrackColor = PrimaryOrange
            )
        )
    }
}