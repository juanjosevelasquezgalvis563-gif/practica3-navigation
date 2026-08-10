package com.example.navigationcompose.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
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
import androidx.navigation.NavController

@Composable
fun HomeScreen(navController: NavController) {

    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF8F8FF))
                .padding(innerPadding)
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Text(
                text = "📚"
            )

            Spacer(
                modifier = Modifier.height(30.dp)
            )

            Text(
                text = "¡Bienvenido a tu"
            )

            Text(
                text = "Biblioteca!"
            )

            Spacer(
                modifier = Modifier.height(15.dp)
            )

            Text(
                text = "Descubre, aprende y reserva"
            )

            Text(
                text = "tus libros favoritos."
            )

            Spacer(
                modifier = Modifier.height(25.dp)
            )

            Button(
                onClick = {
                    navController.navigate("libros")
                }
            ) {
                Text(
                    text = "📖  Ver Libros"
                )
            }
        }
    }
}