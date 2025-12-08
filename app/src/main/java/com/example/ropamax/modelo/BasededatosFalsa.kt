package com.example.ropamax.modelo

object BasededatosFalsa {
    private val usuarios = mutableListOf<Usuario>()

    fun registrar(usuario: Usuario): Boolean {
        if (usuarios.any { it.email == usuario.email || it.rut == usuario.rut }) {
            return false
        }
        usuarios.add(usuario)
        return true
    }

    fun login(email: String, contrasena: String): Usuario? {
        return usuarios.firstOrNull { it.email == email && it.contrasena == contrasena }
    }
}
