package com.example.navigationcompose.ui.navpost

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.navigationcompose.ui.screen.ConfirmacionScreen
import com.example.navigationcompose.ui.screen.DetalleScreen
import com.example.navigationcompose.ui.screen.HomeScreen
import com.example.navigationcompose.ui.screen.LibrosScreen

@Composable
fun Navigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {

        composable("home") {
            HomeScreen(navController)
        }

        composable("libros") {
            LibrosScreen(navController)
        }

        composable("detalle/{id}") { backstack ->

            val id = backstack.arguments?.getString("id")

            DetalleScreen(
                navController,
                id
            )
        }

        composable("confirmacion/{id}") { backstack ->

            val id = backstack.arguments?.getString("id")

            ConfirmacionScreen(
                navController,
                id
            )
        }
    }
}