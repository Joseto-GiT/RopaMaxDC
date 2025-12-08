package com.example.ropamax.navegacion

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ropamax.ui.screen.*
import com.example.ropamax.viewmodel.AuthViewModel
import com.example.ropamax.viewmodel.CarritoViewModel
import com.example.ropamax.viewmodel.ProductoViewModel

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    val authViewModel: AuthViewModel = viewModel()
    val productoViewModel: ProductoViewModel = viewModel()
    val carritoViewModel: CarritoViewModel = viewModel()

    NavHost(navController = navController, startDestination = "registro") {
        composable("registro") {
            RegistroPantalla(navController, authViewModel)
        }
        composable("inicio_sesion") {
            LoginPantalla(navController, authViewModel)
        }

        composable("catalogo") {
            CatalogoPantalla(navController, authViewModel, productoViewModel, carritoViewModel)
        }
        composable("detalle_producto/{productoId}") { backStackEntry ->
            val productoId = backStackEntry.arguments?.getString("productoId")
            DetalleProductoPantalla(navController, productoId, authViewModel, productoViewModel, carritoViewModel)
        }
        composable("carrito") {
            CarritoPantalla(navController, carritoViewModel)
        }
        composable("compra_exitosa") {
            CompraExitosaPantalla(navController)
        }
        composable("compra_rechazada") {
            CompraRechazadaPantalla(navController)
        }
        composable("back_office") {
            BackOfficePantalla(navController, authViewModel)
        }
        composable("agregar_producto") {
            AgregarProductoPantalla(navController)
        }
    }
}
