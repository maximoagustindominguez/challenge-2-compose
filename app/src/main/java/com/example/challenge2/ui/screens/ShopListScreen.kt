package com.example.challenge2.ui.screens

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.challenge2.R
import com.example.challenge2.ui.components.ProductCard

@Composable
fun ShopListScreen(innerPadding: PaddingValues, navController: NavController) {
    // Simulamos una lista de base de datos
    val dummyDescription = "Great warm shoes from the artificial leather. You can buy this model only in our shop"

    // LazyColumn: La lista inteligente que no consume memoria de más
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding) // Respeta la barra de arriba y de abajo del MainLayout
            .padding(horizontal = 16.dp) // Márgenes laterales para que no toque los bordes del celu
    ) {
        // En una app real, acá harías items(listaDeProductos) { producto -> ... }
        // Por ahora, repetimos 5 veces el mismo para probar el diseño
        items(5) {
            ProductCard(
                title = "Leather boots",
                price = "27,5 $",
                description = dummyDescription,
                onClick = { navController.navigate("detail") },
                imageRes = R.drawable.zapatos_test // Tu imagen de prueba,
            )
            ProductCard(
                title = "Zapatillas",
                price = "30,5 $",
                description = dummyDescription,
                onClick = { navController.navigate("detail") },
                imageRes = R.drawable.zapatos_test // Tu imagen de prueba
            )
        }
    }
}