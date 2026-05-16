package com.example.challenge2.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.challenge2.ui.screens.PrimaryOrange
import com.example.challenge2.ui.screens.RubikFontFamily

// --- 1. DIÁLOGO DE ÉXITO (Added to favourites) ---
@Composable
fun SuccessDialog(onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        shape = RoundedCornerShape(28.dp),
        containerColor = Color(0xFFFCFCFC),
        icon = {
            // El circulito con el check arriba
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(Color(0xFFEADDFF), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Check, contentDescription = null, tint = Color(0xFF21005D))
            }
        },
        title = {
            Text(
                text = "Added to favourites",
                fontSize = 24.sp,
                fontFamily = RubikFontFamily,
                fontWeight = FontWeight.Normal,
                color = Color(0xFF1D1B20)
            )
        },
        text = {
            Text(
                text = "Now you can find this product at item favourites",
                fontSize = 14.sp,
                color = Color(0xFF49454F)
            )
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("Ok", color = PrimaryOrange, fontWeight = FontWeight.Medium)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Dismiss", color = PrimaryOrange, fontWeight = FontWeight.Medium)
            }
        }
    )
}

// --- 2. DIÁLOGO DE LISTA (Order list) ---
@Composable
fun OrderListDialog(onDismiss: () -> Unit) {
    // Simulamos los productos seleccionados
    val productos = listOf("Leather boots", "Sneakers", "Yellow Slippers")

    AlertDialog(
        onDismissRequest = onDismiss,
        shape = RoundedCornerShape(28.dp),
        containerColor = Color(0xFFFCFCFC),
        title = {
            Column {
                Text(
                    text = "Order list",
                    fontSize = 24.sp,
                    fontFamily = RubikFontFamily,
                    color = Color(0xFF1D1B20)
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "There are products, which you have chosen to buy. Make the final purchase decision and place an order.",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Normal,
                    color = Color(0xFF49454F),
                    lineHeight = 20.sp
                )
            }
        },
        text = {
            // Lista interna del Pop-up
            LazyColumn(modifier = Modifier.height(200.dp)) {
                itemsIndexed(productos) { index, item ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Número en círculo
                        Box(
                            modifier = Modifier
                                .size(32.dp)
                                .background(PrimaryOrange, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text((index + 1).toString(), color = Color.White, fontSize = 12.sp)
                        }

                        Text(
                            text = item,
                            modifier = Modifier.padding(start = 12.dp).weight(1f),
                            fontSize = 16.sp
                        )

                        // El Checkbox del Figma
                        var checked by remember { mutableStateOf(true) }
                        Checkbox(
                            checked = checked,
                            onCheckedChange = { checked = it },
                            colors = CheckboxDefaults.colors(checkedColor = PrimaryOrange)
                        )
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("Buy", color = PrimaryOrange, fontWeight = FontWeight.Medium)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Back", color = PrimaryOrange, fontWeight = FontWeight.Medium)
            }
        }
    )
}