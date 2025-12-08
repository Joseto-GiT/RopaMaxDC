package com.example.ropamax.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ropamax.modelo.Producto
import com.example.ropamax.repositorio.ProductoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch


class ProductoViewModel : ViewModel() {

    private val repository = ProductoRepository()

    private val _productos = MutableStateFlow<List<Producto>>(emptyList())
    val productos: StateFlow<List<Producto>> = _productos


    fun cargarProductos(context: Context) {
        viewModelScope.launch {
            val productList = repository.obtenerProductos(context)
            _productos.value = productList
        }
    }

    fun buscarPorId(id: String): Producto? {
        return _productos.value.find { it.id == id }
    }
}
