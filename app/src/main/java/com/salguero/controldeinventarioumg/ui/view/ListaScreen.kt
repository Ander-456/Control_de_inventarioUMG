package com.salguero.controldeinventarioumg.ui.view


import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.salguero.controldeinventarioumg.data.model.Producto
import com.salguero.controldeinventarioumg.ui.viewmodel.InventarioViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaScreen(navController: NavController, viewModel: InventarioViewModel) {
    // Estado para la barra de búsqueda
    var searchQuery by remember { mutableStateOf("") }

    // Obtenemos la lista del ViewModel y la filtramos si hay algo escrito en la búsqueda
    val productos = viewModel.listaProductos.filter {
        it.nombre.contains(searchQuery, ignoreCase = true) || it.sku.contains(searchQuery, ignoreCase = true)
    }

    // Barra superior y contenido
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Inventario", fontWeight = FontWeight.Bold) },
                actions = {
                    IconButton(onClick = { navController.navigate("nuevo_producto") }) {
                        Icon(Icons.Default.Add, contentDescription = "Agregar Producto")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues) // Esto evita que el contenido se meta debajo de la TopBar
                .padding(16.dp)
        ) {
            // 1. Barra de Búsqueda
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Buscar producto...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Buscar") },
                singleLine = true
            )

            Spacer(modifier = Modifier.height(16.dp))

            // 2. Lista de Productos
            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(productos) { producto ->
                    ProductoItemCard(producto = producto) {
                        // Al hacer clic en una tarjeta, navegamos al detalle pasando el ID
                        navController.navigate("detalle/${producto.id}")
                    }
                }
            }
        }
    }
}

// Componente para el diseño de cada fila de la lista
@Composable
fun ProductoItemCard(producto: Producto, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clickable { onClick() }, // Hace que toda la tarjeta sea clickeable
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Columna izquierda (Nombre, SKU, Categoría)
            Column(modifier = Modifier.weight(1f)) {
                Text(text = producto.nombre, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                Text(text = producto.sku, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text(text = producto.categoria, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
            }

            // Columna derecha (Precio y Flechita)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "Q${producto.precioVenta}",
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.titleMedium
                )
                Icon(
                    Icons.Default.KeyboardArrowRight,
                    contentDescription = "Ver Detalle",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}