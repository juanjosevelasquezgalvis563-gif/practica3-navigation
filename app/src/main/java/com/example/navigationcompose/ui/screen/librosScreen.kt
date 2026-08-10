package com.example.navigationcompose.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun LibrosScreen(navController: NavController) {

    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF8F8FF))
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {

            Text(
                text = "📖 Mis Libros"
            )

            Text(
                text = "Elige un libro para ver más detalles."
            )

            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = {
                    navController.navigate("detalle/1")
                }
            ) {
                Text(
                    text = "📕 Clean Code     Ver Detalle"
                )
            }

            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = {
                    navController.navigate("detalle/2")
                }
            ) {
                Text(
                    text = "🤖 Kotlin para Android     Ver Detalle"
                )
            }

            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = {
                    navController.navigate("detalle/3")
                }
            ) {
                Text(
                    text = "🏗 Arquitectura de Software     Ver Detalle"
                )
            }

            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = {
                    navController.navigate("detalle/4")
                }
            ) {
                Text(
                    text = "📘 Jetpack Compose     Ver Detalle"
                )
            }
        }
    }
}