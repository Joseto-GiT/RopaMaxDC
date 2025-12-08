package com.example.ropamax.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.ropamax.util.esRutValido
import com.example.ropamax.viewmodel.AuthViewModel

@Composable
fun RegistroPantalla(navController: NavController, viewModel: AuthViewModel) {
    var nombre by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var direccion by remember { mutableStateOf("") } // Se mantiene 'direccion'
    var rut by remember { mutableStateOf("") }
    var contrasena by remember { mutableStateOf("") }
    var confirmarContrasena by remember { mutableStateOf("") } // Nuevo
    var passwordVisible by remember { mutableStateOf(false) } // Nuevo
    var confirmPasswordVisible by remember { mutableStateOf(false) } // Nuevo
    var esRutValidoState by remember { mutableStateOf(true) } // Renombrado para claridad
    var localErrorMessage by remember { mutableStateOf("") } // Nuevo para validaciones locales
    // var isLoading by remember { mutableStateOf(false) } // No se usa si el ViewModel maneja el estado de carga

    val isFormValid = esRutValidoState && nombre.isNotBlank() && email.isNotBlank() &&
            contrasena.isNotBlank() && contrasena == confirmarContrasena && direccion.isNotBlank()


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp), // Aumento de padding para estilo
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Título y subtítulo con nuevo estilo
        Text(
            text = "Crear Cuenta",
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            fontSize = 28.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Completa tus datos para registrarte en RopaMaxDC",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Campo Nombre
        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre completo") },
            leadingIcon = {
                Icon(Icons.Default.Person, contentDescription = "Nombre")
            },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Campo Correo Electrónico
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Correo Electrónico") },
            leadingIcon = {
                Icon(Icons.Default.Email, contentDescription = "Email")
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Campo Dirección (Mantenido del original)
        OutlinedTextField(
            value = direccion,
            onValueChange = { direccion = it },
            label = { Text("Dirección") },
            leadingIcon = {
                Icon(Icons.Default.Person, contentDescription = "Dirección") // Se usa Person genérico
            },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Campo RUT
        OutlinedTextField(
            value = rut,
            onValueChange = {
                rut = it
                esRutValidoState = esRutValido(it) // Uso de la función original
            },
            label = { Text("RUT (ej: 12345678-9)") },
            isError = !esRutValidoState,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        if (!esRutValidoState) {
            Text("RUT no válido", color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodyMedium)
        }


        Spacer(modifier = Modifier.height(16.dp))

        // Campo Contraseña con Toggle de visibilidad
        OutlinedTextField(
            value = contrasena,
            onValueChange = {
                contrasena = it
                localErrorMessage = if (it != confirmarContrasena) "Las contraseñas no coinciden" else ""
            },
            label = { Text("Contraseña") },
            leadingIcon = {
                Icon(Icons.Default.Lock, contentDescription = "Contraseña")
            },
            trailingIcon = {
                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                    Icon(
                        imageVector = if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                        contentDescription = if (passwordVisible) "Ocultar contraseña" else "Mostrar contraseña"
                    )
                }
            },
            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Campo Confirmar Contraseña con Toggle de visibilidad
        OutlinedTextField(
            value = confirmarContrasena,
            onValueChange = {
                confirmarContrasena = it
                localErrorMessage = if (it != contrasena) "Las contraseñas no coinciden" else ""
            },
            label = { Text("Confirmar contraseña") },
            leadingIcon = {
                Icon(Icons.Default.Lock, contentDescription = "Confirmar contraseña")
            },
            trailingIcon = {
                IconButton(onClick = { confirmPasswordVisible = !confirmPasswordVisible }) {
                    Icon(
                        imageVector = if (confirmPasswordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                        contentDescription = if (confirmPasswordVisible) "Ocultar contraseña" else "Mostrar contraseña"
                    )
                }
            },
            visualTransformation = if (confirmPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            isError = contrasena.isNotBlank() && confirmarContrasena.isNotBlank() && contrasena != confirmarContrasena,
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        // Mostrar mensaje de error local (contraseñas no coinciden)
        if (contrasena.isNotBlank() && confirmarContrasena.isNotBlank() && contrasena != confirmarContrasena) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Las contraseñas no coinciden",
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center
            )
        }


        Spacer(modifier = Modifier.height(24.dp))

        // Botón Registrarse
        Button(
            onClick = {
                if (isFormValid) {
                    // Llamada a la lógica original del ViewModel
                    if (viewModel.registrar(nombre, email, contrasena, direccion, rut)) {
                        navController.navigate("inicio_sesion")
                    }
                }
            },
            // Uso de la validación combinada (original + contraseñas/dirección)
            enabled = isFormValid,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
        ) {
            Text("Registrarse", fontSize = 16.sp)
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Mensaje del ViewModel (Mantenido del original)
        // Se usa un key para forzar la actualización si solo cambia el mensaje
        key(viewModel.mensaje.value) {
            if (viewModel.mensaje.value.isNotEmpty()) {
                Text(
                    viewModel.mensaje.value,
                    color = MaterialTheme.colorScheme.error,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))
            }
        }

        // Botón Iniciar Sesión
        TextButton(
            onClick = { navController.navigate("inicio_sesion") }, // Uso de la navegación original
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("¿Ya tienes cuenta? Inicia sesión aquí")
        }
    }
}