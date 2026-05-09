package com.salquero.controldeiventarioumg.ui.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.salguero.controldeinventarioumg.ui.viewmodel.InventarioViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetalleScreen(navController: NavController, viewModel: InventarioViewModel, productoId: String) {
    // Buscamos el producto en el ViewModel usando el ID
    val producto = viewModel.obtenerProductoPorId(productoId)

    // Muestra un mensaje por si no se encuentra el producto
    if (producto == null) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Producto no encontrado")
        }
        return
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detalle", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    // Botón para regresar a la lista
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Regresar")
                    }
                },

                )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // 1. Encabezado del Producto
            Text(text = producto.nombre, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
            Text(text = producto.sku, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)

            Spacer(modifier = Modifier.height(12.dp))

            // Etiqueta de Stock (Verde si hay, Roja si no)
            Surface(
                color = if (producto.enStock) Color(0xFF4CAF50) else Color(0xFFE53935),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text(
                    text = if (producto.enStock) "En stock" else "Sin stock",
                    color = Color.White,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp),
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.labelLarge
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            // 2. Tarjeta de Información
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("INFORMACIÓN", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                    HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

                    // Usamos una función auxiliar para no repetir código (definida abajo)
                    InfoRow("Categoría", producto.categoria)
                    InfoRow("Precio venta", "Q${String.format("%.2f", producto.precioVenta)}")
                    InfoRow("Precio costo", "Q${String.format("%.2f", producto.precioCosto)}")
                    InfoRow("Stock actual", "${producto.stockActual} unidades")

                }
            }

            // Empuja los botones al fondo de la pantalla
            Spacer(modifier = Modifier.weight(1f))

            // 3.Botone para aumentar o disminuir el stock
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp) // Espacio entre botones
            ) {
                Button(
                    onClick = { viewModel.actualizarStock(producto.id, 1) }, // Llama a la función sumando 1
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text("Agregar")
                }

                OutlinedButton(
                    onClick = { viewModel.actualizarStock(producto.id, -1) }, // Llama a la función restando 1
                    modifier = Modifier.weight(1f)
                ) {
                    Text("- Retirar")
                }
            }
        }
    }
}

//  dibuja cada fila de información de forma limpia
@Composable
fun InfoRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(text = value, fontWeight = FontWeight.SemiBold)
    }
}