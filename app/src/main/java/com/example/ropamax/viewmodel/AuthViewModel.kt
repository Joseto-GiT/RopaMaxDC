package com.example.ropamax.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.ropamax.modelo.BasededatosFalsa
import com.example.ropamax.modelo.Usuario

class AuthViewModel : ViewModel() {

    var mensaje = mutableStateOf("")
        private set

    var usuarioActual = mutableStateOf<Usuario?>(null)
        private set
    
    var esAdmin = mutableStateOf(false)
        private set

    fun registrar(nombre: String, email: String, contrasena: String, direccion: String, rut: String): Boolean {

        if (nombre.isBlank() || email.isBlank() || contrasena.isBlank() || direccion.isBlank() || rut.isBlank()) {
            mensaje.value = "Todos los campos son obligatorios."
            return false
        }

        if (!email.contains("@") || !email.contains(".")) {
            mensaje.value = "Por favor, ingrese un correo electrónico válido."
            return false
        }
        if (contrasena.length < 6) {
            mensaje.value = "La contraseña debe tener al menos 6 caracteres."
            return false
        }

        val nuevoUsuario = Usuario(nombre, email, contrasena, direccion, rut)
        return if (BasededatosFalsa.registrar(nuevoUsuario)) {
            mensaje.value = "¡Registro exitoso! Ya puedes iniciar sesión."
            true
        } else {
            mensaje.value = "El correo electrónico o RUT ya están registrados."
            false
        }
    }

    fun login(email: String, contrasena: String): Boolean {

        if (email == "admin@autoelite.com" && contrasena == "admin1234") {
            usuarioActual.value = Usuario("Admin", email, "", "", "") // Usuario temporal para la sesión
            esAdmin.value = true
            mensaje.value = "Inicio de sesión de administrador exitoso."
            return true
        }
        
        esAdmin.value = false
        val usuario = BasededatosFalsa.login(email, contrasena)
        return if (usuario != null) {
            usuarioActual.value = usuario
            mensaje.value = "Inicio de sesión exitoso. ¡Bienvenido, ${usuario.nombre}!"
            true
        } else {
            mensaje.value = "Credenciales inválidas. Por favor, inténtalo de nuevo."
            false
        }
    }

    fun logout() {
        usuarioActual.value = null
        esAdmin.value = false
        mensaje.value = ""
    }
}
