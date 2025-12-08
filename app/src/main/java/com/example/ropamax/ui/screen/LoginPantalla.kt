package com.example.ropamax.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import com.example.ropamax.viewmodel.AuthViewModel

@Composable
fun LoginPantalla(navController: NavController, viewModel: AuthViewModel) {
    var email by remember { mutableStateOf("") }
    var contrasena by remember { mutableStateOf("") }

    // se usa un Box para centrar el contenido verticalmente en toda la pantalla.
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp), // Aumentamos el padding horizontal.
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 400.dp), // Limitamos el ancho máximo del formulario.
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Iniciar Sesión",
                style = MaterialTheme.typography.headlineLarge,
                modifier = Modifier.padding(bottom = 32.dp)
            )
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Correo Electrónico") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))
            OutlinedTextField(
                value = contrasena,
                onValueChange = { contrasena = it },
                label = { Text("Contraseña") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(24.dp))
            Button(
                onClick = {
                    if (viewModel.login(email, contrasena)) {
                        val rutaDestino = if (viewModel.esAdmin.value) "back_office" else "catalogo"
                        navController.navigate(rutaDestino) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                inclusive = true
                            }
                            launchSingleTop = true
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.medium // bordes un poco redondiados
            ) {
                Text(text = "Iniciar Sesión", modifier = Modifier.padding(vertical = 8.dp))
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = viewModel.mensaje.value,
                color = if (viewModel.mensaje.value.contains("inválidas")) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(16.dp))
            TextButton(onClick = { navController.navigate("registro") }) {
                Text("¿No tienes cuenta? Regístrate")
            }
        }
    }
}
