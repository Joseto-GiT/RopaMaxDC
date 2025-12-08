package com.example.ropamax.modelo

import com.google.gson.annotations.SerializedName

data class Producto(
    val id: String,
    @SerializedName("name")
    val nombre: String,
    @SerializedName("price")
    val precio: Double,
    @SerializedName("description")
    val descripcion: String,
    @SerializedName("imageUrl")
    val imagenUrl: String,
    @SerializedName("category")
    val categoria: String
)
