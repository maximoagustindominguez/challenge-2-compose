package com.example.challenge2.ui.components // Ajustá a tu package

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.challenge2.R
import com.example.challenge2.ui.screens.PrimaryOrange // Reutilizamos el color que definiste en MainLayout

@Composable
fun ProductCard(
    title: String,
    price: String,
    description: String,
    imageRes: Int,
    onClick: () -> Unit
) {
    var showSuccessDialog by remember { mutableStateOf(false) }
    Box(modifier = Modifier.fillMaxSize()) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onClick() }
                .padding(vertical = 8.dp), // Espacio entre tarjeta y tarjeta
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFFCFCFC)),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column {
                // 1. LA IMAGEN (Ocupa la mitad superior)
                Image(
                    painter = painterResource(id = imageRes),
                    contentDescription = title,
                    contentScale = ContentScale.Crop, // Recorta la imagen para que llene el rectángulo perfecto
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp) // Altura fija para la foto
                )

                // 2. EL CONTENIDO (Textos y botones)
                Column(modifier = Modifier.padding(16.dp)) {
                    // Título
                    Text(
                        text = title,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold, // Roboto 700
                        color = Color(0xFF201A18)
                    )

                    // Precio
                    Text(
                        text = price,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Normal, // Roboto 400
                        color = Color(0xFF52433E),
                        modifier = Modifier.padding(top = 4.dp)
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Descripción
                    Text(
                        text = description,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Normal, // Roboto 400
                        color = Color(0xFF52433E)
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    // Fila de Botones (Alineados a la derecha)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Botón "Add to favourite" (Bordeado)
                        OutlinedButton(
                            onClick = { showSuccessDialog = true },
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = PrimaryOrange),
                            border = BorderStroke(1.dp, PrimaryOrange)
                        ) {
                            Text(
                                text = "Add to favourite",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Medium // Roboto 500
                            )
                        }

                        Spacer(modifier = Modifier.width(8.dp))

                        // Botón "Buy" (Relleno)
                        Button(
                            onClick = { /* Acción de compra */ },
                            colors = ButtonDefaults.buttonColors(containerColor = PrimaryOrange)
                        ) {
                            Text(
                                text = "Buy",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Medium, // Roboto 500
                                color = Color.White
                            )
                        }
                    }
                }
            }
        }
    }
    if (showSuccessDialog) {
        SuccessDialog(
            onDismiss = { showSuccessDialog = false } // Cuando el usuario toca "Ok", lo volvemos a ocultar (false)
        )
    }
}

@Composable
fun HorizontalProductCard(
    number: Int,
    title: String,
    price: String,
    imageRes: Int
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .height(80.dp), // Altura fija como pide el Figma
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFCFCFC)),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically // Centra todo a lo alto
        ) {
            // 1. EL NÚMERO (Usamos el concepto nuevo del Box)
            Box(
                modifier = Modifier
                    .padding(horizontal = 16.dp)
                    .size(40.dp)
                    .background(color = PrimaryOrange, shape = androidx.compose.foundation.shape.CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = number.toString(),
                    color = Color.White,
                    fontWeight = FontWeight.Medium
                )
            }

            // 2. TEXTOS (Usamos weight para que ocupe todo el espacio sobrante del medio)
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium, // Roboto 500
                    color = Color(0xFF201A18)
                )
                Text(
                    text = price,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Normal, // Roboto 400
                    color = Color(0xFF52433E)
                )
            }

            // 3. LA IMAGEN (Alineada a la derecha por el weight de los textos)
            Image(
                painter = painterResource(id = imageRes),
                contentDescription = title,
                contentScale = ContentScale.Crop, // Recorta para llenar el cuadrado
                modifier = Modifier.size(80.dp) // Cuadrado perfecto de 80x80
            )
        }
    }
}