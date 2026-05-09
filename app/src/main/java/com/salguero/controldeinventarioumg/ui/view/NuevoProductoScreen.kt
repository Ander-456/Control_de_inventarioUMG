package com.salquero.controldeiventarioumg.ui.view

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.salguero.controldeinventarioumg.data.model.Producto
import com.salguero.controldeinventarioumg.ui.viewmodel.InventarioViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NuevoProductoScreen(navController: NavController, viewModel: InventarioViewModel) {
    // Esto es para poder mostrar el mensajito abajo
    val context = LocalContext.current

    // Sirve para guardar lo que se escribe en cada campo
    var nombre by remember { mutableStateOf("") }
    var sku by remember { mutableStateOf("") }
    var categoria by remember { mutableStateOf("") }
    var precioVenta by remember { mutableStateOf("") }
    var precioCosto by remember { mutableStateOf("") }
    var stockInicial by remember { mutableStateOf("") }
    var stockMinimo by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Nuevo producto", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Regresar")
                    }
                }
            )
        }
    ) { paddingValues ->
        // Usamos verticalScroll para tener un scroll vertical si el contenido es largo
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre del producto *") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = sku,
                onValueChange = { sku = it },
                label = { Text("SKU / Código *") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = categoria,
                onValueChange = { categoria = it },
                label = { Text("Categoría *") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            // pone los precios en la misma fila
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                OutlinedTextField(
                    value = precioVenta,
                    onValueChange = { precioVenta = it },
                    label = { Text("Precio venta *") },
                    modifier = Modifier.weight(1f),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true
                )
                OutlinedTextField(
                    value = precioCosto,
                    onValueChange = { precioCosto = it },
                    label = { Text("Precio costo") },
                    modifier = Modifier.weight(1f),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true
                )
            }

            // Ponemos los stocks en la misma fila
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                OutlinedTextField(
                    value = stockInicial,
                    onValueChange = { stockInicial = it },
                    label = { Text("Stock inicial *") },
                    modifier = Modifier.weight(1f),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true
                )
            }

            Spacer(modifier = Modifier.weight(1f)) // Esto manda el botón hasta abajo

            Button(
                onClick = {
                    // Validacion de campos, para que no rompa la app al enviar datos vacios
                    if (nombre.isNotBlank() && sku.isNotBlank() && categoria.isNotBlank() && precioVenta.isNotBlank() && stockInicial.isNotBlank()) {

                        // Convertir texto a numero
                        val nuevoProducto = Producto(
                            nombre = nombre,
                            sku = sku,
                            categoria = categoria,
                            precioVenta = precioVenta.toDoubleOrNull() ?: 0.0,
                            precioCosto = precioCosto.toDoubleOrNull() ?: 0.0,
                            stockActual = stockInicial.toIntOrNull() ?: 0,
                            stockMinimo = stockMinimo.toIntOrNull() ?: 0
                        )

                        // Lo guardamos en el ViewModel
                        viewModel.agregarProducto(nuevoProducto)

                        // Avisamos al usuario y regresamos a la lista
                        Toast.makeText(context, "Producto guardado", Toast.LENGTH_SHORT).show()
                        navController.popBackStack()
                    } else {
                        Toast.makeText(context, "Por favor llena los campos obligatorios", Toast.LENGTH_SHORT).show()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp)
                    .height(50.dp)
            ) {
                Text("GUARDAR PRODUCTO", fontWeight = FontWeight.Bold)
            }
        }
    }
}