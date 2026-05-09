package com.salguero.controldeinventarioumg.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.salguero.controldeinventarioumg.ui.view.ListaScreen
import com.salguero.controldeinventarioumg.ui.viewmodel.InventarioViewModel
import com.salquero.controldeiventarioumg.ui.view.DetalleScreen
import com.salquero.controldeiventarioumg.ui.view.NuevoProductoScreen


@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    // Para instanciar el viewmodel solo una vez y se lo pasamos a las pantallas
    val viewModel: InventarioViewModel = viewModel()

    NavHost(navController = navController, startDestination = "lista") {

        // Ruta 1: Pantalla principal
        composable("lista") {
            ListaScreen(navController, viewModel)
        }

        // Ruta 2: Pantalla para agregar producto
        composable("nuevo_producto") {
            NuevoProductoScreen(navController, viewModel)
        }

        // Ruta 3: Pantalla de detalle
        composable(
            route = "detalle/{productoId}",
            arguments = listOf(navArgument("productoId") { type = NavType.StringType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getString("productoId") ?: ""
            DetalleScreen(navController, viewModel, id)
        }
    }
}