package com.salguero.controldeinventarioumg.ui.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.salguero.controldeinventarioumg.data.model.Producto


class InventarioViewModel : ViewModel() {

    // La base de datos en memoria, mutableStateListOf es para poder modificar la lista
    private val _listaProductos = mutableStateListOf<Producto>(

        Producto(
            nombre = "Laptop HP 15\"",
            sku = "SKU-0042",
            categoria = "Electrónica",
            precioVenta = 4500.00,
            precioCosto = 3200.00,
            stockActual = 24,
            stockMinimo = 5
        ),
        Producto(
            nombre = "Samsung A54",
            sku = "SKU-9871",
            categoria = "Electrónica",
            precioVenta = 2800.00,
            precioCosto = 2100.00,
            stockActual = 10,
            stockMinimo = 3
        )
    )

    // Exposicion de la lista para que la iu la pueda mostrar
    val listaProductos: List<Producto> get() = _listaProductos

    // Permite agregar nuevo producto
    fun agregarProducto(producto: Producto) {
        _listaProductos.add(producto)
    }

    // Función para buscar un producto por su ID
    fun obtenerProductoPorId(id: String): Producto? {
        return _listaProductos.find { it.id == id }
    }

    // Función para aumentar o disminuir el stock
    fun actualizarStock(id: String, cantidadCambio: Int) {
        val index = _listaProductos.indexOfFirst { it.id == id }

        if (index != -1) {
            val productoActual = _listaProductos[index]
            val nuevoStock = productoActual.stockActual + cantidadCambio

            // Verificamos que el stock no quede en números negativos
            if (nuevoStock >= 0) {
                _listaProductos[index] = productoActual.copy(stockActual = nuevoStock)
            }
        }
    }
}