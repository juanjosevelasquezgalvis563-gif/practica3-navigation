package com.example.navigationcompose.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun DetalleScreen(
    navController: NavController,
    id: String?
) {

    val libro = when (id) {
        "1" -> "Clean Code"
        "2" -> "Kotlin para Android"
        "3" -> "Arquitectura de Software"
        "4" -> "Jetpack Compose"
        else -> "Libro"
    }

    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(innerPadding)
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Text(
                text = "📥 Parámetro recibido",
                color = Color(0xFFFF8C00)
            )

            Spacer(
                modifier = Modifier.height(20.dp)
            )

            Text(
                text = "📕",
                fontSize = 100.sp
            )

            Spacer(
                modifier = Modifier.height(15.dp)
            )

            Text(
                text = "Nombre: $libro"
            )

            Text(
                text = "Autor: Robert C. Martin"
            )

            Text(
                text = "Categoría: Programación",
                color = Color(0xFF3F51B5)
            )

            Spacer(
                modifier = Modifier.height(15.dp)
            )

            Text(
                text = "Descripción:"
            )

            Text(
                text = "Guía práctica para escribir código limpio, legible y mantenible."
            )

            Spacer(
                modifier = Modifier.height(25.dp)
            )

            Button(
                onClick = {
                    navController.navigate("confirmacion/$id")
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFFF8C00)
                )
            ) {
                Text(
                    text = "🔖 Reservar Libro"
                )
            }
        }
    }
}