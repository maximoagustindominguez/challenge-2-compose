package com.example.challenge2.ui.screens // Ajustá a tu package

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

// Colores para el detalle del producto
val UnselectedGray = Color(0xFFE5E5E5)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ItemDetailScreen(innerPadding: PaddingValues, navController: NavController) {
    // ESTADOS PARA EL MENÚ DESPLEGABLE (Talles)
    var expanded by remember { mutableStateOf(false) }
    var selectedSize by remember { mutableStateOf("") }
    val talles = listOf("38", "39", "40", "41", "42") // Opciones simuladas

    // ESTADO PARA LA CANTIDAD
    var count by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
            .padding(horizontal = 32.dp), // Márgenes laterales anchos como en Figma
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(48.dp))

        // --- TÍTULO 1: SELECT SIZE ---
        Text(
            text = "Select size",
            fontSize = 24.sp,
            fontWeight = FontWeight.Normal, // Roboto 400
            color = TextDark
        )

        Spacer(modifier = Modifier.height(16.dp))

        // --- EL COMBOBOX (Menú Desplegable) ---
        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = it }
        ) {
            // El campo que se ve siempre
            OutlinedTextField(
                value = selectedSize,
                onValueChange = {},
                readOnly = true, // Evita que el teclado se abra para tipear letras
                label = { Text("Label") }, // El textito que flota
                placeholder = { Text("Input") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedBorderColor = UnselectedGray,
                    focusedBorderColor = PrimaryOrange,
                    focusedLabelColor = PrimaryOrange
                ),
                modifier = Modifier
                    .menuAnchor(type = ExposedDropdownMenuAnchorType.PrimaryNotEditable) // Le avisamos que NO se puede tipear
                    .fillMaxWidth()
            )

            // La listita emergente
            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                talles.forEach { talle ->
                    DropdownMenuItem(
                        text = { Text(talle) },
                        onClick = {
                            selectedSize = talle
                            expanded = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(48.dp))

        // --- TÍTULO 2: COUNT OF PRODUCT ---
        Text(
            text = "Count of product", // Corregimos el "producy" del diseñador ;)
            fontSize = 24.sp,
            fontWeight = FontWeight.Normal, // Roboto 400
            color = TextDark
        )

        Spacer(modifier = Modifier.height(16.dp))

        // --- INPUT DE CANTIDAD (Solo números) ---
        OutlinedTextField(
            value = count,
            onValueChange = { count = it },
            label = { Text("Label") },
            placeholder = { Text("Input") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), // ¡Nuestro nuevo concepto!
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = UnselectedGray,
                focusedBorderColor = PrimaryOrange,
                focusedLabelColor = PrimaryOrange
            ),
            modifier = Modifier.fillMaxWidth()
        )

        // Este Spacer actúa como un resorte: empuja los botones hacia el fondo de la pantalla
        Spacer(modifier = Modifier.weight(1f))

        // --- FILA DE BOTONES INFERIORES ---
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 32.dp),
            horizontalArrangement = Arrangement.SpaceBetween // Los separa a los extremos
        ) {
            // Botón BACK
            OutlinedButton(
                onClick = { navController.popBackStack() },
                border = BorderStroke(1.dp, PrimaryOrange),
                modifier = Modifier.width(120.dp)
            ) {
                Text(
                    text = "Back",
                    color = PrimaryOrange,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                )
            }

            // Botón BUY
            Button(
                onClick = { /* Comprar */ },
                colors = ButtonDefaults.buttonColors(containerColor = PrimaryOrange),
                modifier = Modifier.width(120.dp)
            ) {
                Text(
                    text = "Buy",
                    color = Color.White,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}