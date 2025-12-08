package com.example.ropamax.repositorio

import android.content.Context
import android.util.Log
import com.example.ropamax.modelo.Producto
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class ProductoRepository {

    fun obtenerProductos(context: Context): List<Producto> {
        return try {
            val jsonString = context.assets.open("products.json")
                .bufferedReader()
                .use { it.readText() }
            val listType = object : TypeToken<List<Producto>>() {}.type
            Gson().fromJson(jsonString, listType) ?: emptyList()
        } catch (e: Exception) { // Captura cualquier excepción (IO, JSON, etc.)
            Log.e("ProductoRepository", "Error al leer o parsear products.json", e)
            emptyList() // Devuelve una lista vacía para evitar el crash
        }
    }
}
