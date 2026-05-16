package com.example.challenge2.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.challenge2.R
import com.example.challenge2.ui.components.ProfileTextField

// Colores del Figma
val ProfileNameColor = Color(0xFF262422)
val ProfileLabelColor = Color(0xFF85736D)
val ProfileInputColor = Color(0xFFABABAB)
val SubtitleColor = Color(0xFFADADAD)

// 1. Declaramos la familia Poppins con sus dos pesos
val PoppinsFontFamily = FontFamily(
    Font(R.font.poppins_medium, FontWeight.Medium),    // 500
    Font(R.font.poppins_semibold, FontWeight.SemiBold) // 600
)

@Composable
fun ProfileScreen(innerPadding: PaddingValues) {
    // Estados para los inputs (arrancan con los valores falsos del Figma)
    var email by remember { mutableStateOf("xxx@gmail.com") }
    var phone by remember { mutableStateOf("+5493123135") }
    var website by remember { mutableStateOf("www.google.com") }
    var password by remember { mutableStateOf("xxxxxxxxxxxxxxx") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
            .padding(horizontal = 24.dp), // Margen general
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(32.dp))

        // --- EL AVATAR CON EL LAPICITO SUPERPUESTO ---
        Box(
            contentAlignment = Alignment.BottomEnd,
            modifier = Modifier.size(140.dp) // Tamaño del contenedor del avatar
        ) {
            // La Foto
            Image(
                painter = painterResource(id = R.drawable.avatar_test), // Tu foto de prueba
                contentDescription = "Avatar",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(120.dp)
                    .clip(CircleShape)
                    .align(Alignment.Center)
            )

            // El Lapicito (Badge naranja)
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .offset(x = (-8).dp, y = (-8).dp) // Lo acomodamos un toque hacia adentro
                    .background(PrimaryOrange, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Edit,
                    contentDescription = "Edit Profile",
                    tint = Color.White,
                    modifier = Modifier.size(18.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // --- TEXTOS DEL PERFIL ---
        Text(
            text = "Martin",
            fontSize = 20.sp,
            fontFamily = PoppinsFontFamily,
            fontWeight = FontWeight.SemiBold, // 600
            color = ProfileNameColor
        )
        Text(
            text = "UI UX DESIGN",
            fontSize = 14.sp,
            fontFamily = PoppinsFontFamily,
            fontWeight = FontWeight.Medium, // 500
            color = SubtitleColor
        )

        Spacer(modifier = Modifier.height(32.dp))

        // --- FORMULARIO (Reutilizando nuestro componente) ---
        ProfileTextField(
            label = "E-Mail Address",
            value = email,
            onValueChange = { email = it },
            icon = Icons.Default.Email
        )

        Spacer(modifier = Modifier.height(16.dp))

        ProfileTextField(
            label = "Phone Number",
            value = phone,
            onValueChange = { phone = it },
            icon = Icons.Default.Phone
        )

        Spacer(modifier = Modifier.height(16.dp))

        ProfileTextField(
            label = "Web Site",
            value = website,
            onValueChange = { website = it },
            icon = Icons.Default.Settings // Usamos la tuerquita
        )

        Spacer(modifier = Modifier.height(16.dp))

        ProfileTextField(
            label = "Password",
            value = password,
            onValueChange = { password = it },
            icon = Icons.Default.Lock
        )
    }
}

