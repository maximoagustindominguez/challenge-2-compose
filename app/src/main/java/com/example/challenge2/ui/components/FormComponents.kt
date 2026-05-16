package com.example.challenge2.ui.components // Asegurate que coincida con tu paquete

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.LocalTextStyle
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.challenge2.R
import com.example.challenge2.ui.screens.PrimaryOrange
import com.example.challenge2.ui.screens.RubikFontFamily

// Movimos la familia Poppins acá para que la use el input
val PoppinsFontFamily = FontFamily(
    Font(R.font.poppins_medium, FontWeight.Medium),
    Font(R.font.poppins_semibold, FontWeight.SemiBold)
)

@Composable
fun ProfileTextField(
    label: String,
    value: String,
    onValueChange : (String) -> Unit,
icon: ImageVector
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = {
            Text(
                text = label,
                fontFamily = RubikFontFamily,
                color = Color(0xFF85736D)
            )
        },
        trailingIcon = {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = Color(0xFFABABAB)
            )
        },
        textStyle = LocalTextStyle.current.copy(
            fontFamily = PoppinsFontFamily,
            fontWeight = FontWeight.Medium,
            fontSize = 14.sp,
            color = Color(0xFFABABAB)
        ),
        colors = OutlinedTextFieldDefaults.colors(
            unfocusedBorderColor = Color(0xFFE5E5E5),
            focusedBorderColor = PrimaryOrange,
            focusedLabelColor = PrimaryOrange
        ),
        modifier = Modifier.fillMaxWidth(),
        shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp)
    )
}