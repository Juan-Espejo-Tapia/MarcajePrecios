package com.example.marcajeprecios

import java.util.Locale

data class Producto(
    val codigoBarras: String,
    val nombre: String,
    val precio: Int
) {
    fun precioFormateado(): String {
        val conPuntos = String.format(Locale.US, "%,d", precio).replace(",", ".")
        return "$" + conPuntos
    }
}