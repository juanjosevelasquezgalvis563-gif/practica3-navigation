package com.example.navigationcompose.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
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
fun ConfirmacionScreen(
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
                .background(Color(0xFFF3FFF3))
                .padding(innerPadding)
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Text(
                text = "✓",
                color = Color(0xFF16A34A),
                fontSize = 100.sp
            )

            Spacer(
                modifier = Modifier.height(20.dp)
            )

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(
                    text = "✓",
                    color = Color(0xFF16A34A),
                    fontSize = 25.sp
                )

                Text(
                    text = " Reserva Exitosa",
                    color = Color(0xFF16A34A),
                    fontSize = 22.sp
                )
            }

            Spacer(
                modifier = Modifier.height(30.dp)
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White)
                    .padding(20.dp)
            ) {

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Text(
                        text = "📖",
                        fontSize = 30.sp
                    )

                    Text(
                        text = "  Libro: $libro",
                        fontSize = 18.sp
                    )
                }

                Spacer(
                    modifier = Modifier.height(20.dp)
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Text(
                        text = "📅",
                        fontSize = 30.sp
                    )

                    Text(
                        text = "  Fecha: 15/06/2026",
                        fontSize = 18.sp
                    )
                }
            }

            Spacer(
                modifier = Modifier.height(30.dp)
            )

            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = {
                    navController.navigate("home")
                }
            ) {

                Text(
                    text = "🏠  Volver al Inicio",
                    fontSize = 18.sp
                )
            }
        }
    }
}