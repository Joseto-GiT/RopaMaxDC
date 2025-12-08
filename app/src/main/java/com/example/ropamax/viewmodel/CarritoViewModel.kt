package com.example.ropamax.viewmodel

import androidx.lifecycle.ViewModel
import com.example.ropamax.modelo.CarritoItem
import com.example.ropamax.modelo.Producto
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class CarritoViewModel : ViewModel() {

    private val _items = MutableStateFlow<List<CarritoItem>>(emptyList())
    val items: StateFlow<List<CarritoItem>> = _items

    fun agregarAlCarrito(producto: Producto) {
        val itemsActuales = _items.value.toMutableList()
        val itemExistente = itemsActuales.find { it.producto.id == producto.id }
        if (itemExistente != null) {
            itemExistente.cantidad++
        } else {
            itemsActuales.add(CarritoItem(producto, 1))
        }
        _items.value = itemsActuales
    }

    fun removerDelCarrito(item: CarritoItem) {
        val itemsActuales = _items.value.toMutableList()
        itemsActuales.remove(item)
        _items.value = itemsActuales
    }

    fun actualizarCantidad(item: CarritoItem, cantidad: Int) {
        val itemsActuales = _items.value.toMutableList()
        val itemEncontrado = itemsActuales.find { it.producto.id == item.producto.id }
        if (itemEncontrado != null && cantidad > 0) {
            itemEncontrado.cantidad = cantidad
        }
        _items.value = itemsActuales
    }


    fun vaciarCarrito() {
        _items.value = emptyList()
    }
}
