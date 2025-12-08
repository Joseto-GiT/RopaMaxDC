package com.example.ropamax.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.example.ropamax.viewmodel.AuthViewModel
import com.example.ropamax.viewmodel.CarritoViewModel
import com.example.ropamax.viewmodel.ProductoViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetalleProductoPantalla(
    navController: NavController,
    productoId: String?,
    authViewModel: AuthViewModel,
    productoViewModel: ProductoViewModel,
    carritoViewModel: CarritoViewModel
) {
    val producto = productoId?.let { productoViewModel.buscarPorId(it) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(producto?.nombre ?: "Detalle del Producto") },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Volver")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        }
    ) { paddingValues ->
        Box(modifier = Modifier.fillMaxSize().padding(paddingValues)) {
            producto?.let {
                Column(modifier = Modifier.padding(16.dp)) {
                    Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                        Image(
                            painter = rememberAsyncImagePainter(it.imagenUrl),
                            contentDescription = null,
                            modifier = Modifier
                                .height(300.dp)
                                .fillMaxWidth(),
                            contentScale = ContentScale.Crop
                        )
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(text = it.nombre, style = MaterialTheme.typography.headlineMedium)
                    
                    val precio = it.precio
                    val precioFormatted = if (precio % 1.0 == 0.0) {
                        String.format("%,d", precio.toLong())
                    } else {
                        String.format("%,.2f", precio)
                    }
                    Text(
                        text = "$$precioFormatted",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.primary
                    )

                    Spacer(modifier = Modifier.height(16.dp))
                    Text(text = it.descripcion, style = MaterialTheme.typography.bodyLarge)
                    Spacer(modifier = Modifier.weight(1f)) // Empuja el botón hacia abajo
                    Button(
                        onClick = { carritoViewModel.agregarAlCarrito(it) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = MaterialTheme.shapes.medium
                    ) {
                        Text("Agregar al Carrito", modifier = Modifier.padding(vertical = 8.dp))
                    }
                }
            } ?: run {
                // Muestra un mensaje si el producto no se encuentra
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Producto no encontrado")
                }
            }
        }
    }
}
