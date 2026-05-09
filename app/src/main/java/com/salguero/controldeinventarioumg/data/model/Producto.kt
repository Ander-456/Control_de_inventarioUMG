package com.salguero.controldeinventarioumg.data.model
import java.util.UUID

data class Producto(
    val id: String = UUID.randomUUID().toString(), // Para poder generar un id
    val nombre: String,
    val sku: String,
    val categoria: String,
    val precioVenta: Double,
    val precioCosto: Double,
    val stockActual: Int,
    val stockMinimo: Int
) {
    // Sirve para saber si el stock es bajo
    val enStock: Boolean get() = stockActual > 0
}