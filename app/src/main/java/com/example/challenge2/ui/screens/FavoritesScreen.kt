package com.example.challenge2.ui.screens // Ajustá a tu package

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.challenge2.R // Ajustá a tu package
import com.example.challenge2.ui.components.HorizontalProductCard
import com.example.challenge2.ui.components.OrderListDialog

@Composable
fun FavoritesScreen(innerPadding: PaddingValues) {
    var showOrderDialog by remember { mutableStateOf(false) }

    Box {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally // Para que el botón del final quede centrado
        ) {

            item { Spacer(modifier = Modifier.height(16.dp)) } // Respiro arriba

            // Dibujamos las 3 tarjetas simuladas
            items(3) { index ->
                HorizontalProductCard(
                    number = index + 1, // Para que diga 1, 2, 3...
                    title = "Leather boots",
                    price = "27,5 $",
                    imageRes = R.drawable.zapatos_test // Reutilizamos la misma imagen
                )
            }

            // El Botón "Buy" del final de la lista
            item {
                Spacer(modifier = Modifier.height(32.dp))

                Button(
                    onClick = { showOrderDialog = true },
                    colors = ButtonDefaults.buttonColors(containerColor = PrimaryOrange),
                    modifier = Modifier.height(40.dp)
                ) {
                    // El ícono de "+" que ya viene en Android
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Add",
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Buy",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.White
                    )
                }

                Spacer(modifier = Modifier.height(32.dp)) // Respiro abajo
            }
        }
    }
    if (showOrderDialog) {
        OrderListDialog(onDismiss = { showOrderDialog = false })
    }
}