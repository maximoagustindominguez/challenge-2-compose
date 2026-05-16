package com.example.challenge2
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.challenge2.ui.screens.MainLayout // Asegurate de que esto coincida con tu paquete
import com.example.challenge2.ui.theme.Challenge2Theme // Esto usa el tema por defecto de tu app

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Envolvemos nuestra app en el tema principal
            Challenge2Theme {
                // ¡Acá llamamos a nuestro andamio maestro!
                MainLayout()
            }
        }
    }
}