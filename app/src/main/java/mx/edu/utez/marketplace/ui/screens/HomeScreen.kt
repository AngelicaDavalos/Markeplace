package mx.edu.utez.marketplace.ui.screens

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import mx.edu.utez.marketplace.ui.components.ProductoCard
import mx.edu.utez.marketplace.ui.viewModel.ProductoViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: ProductoViewModel
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Marketplace") },
                actions = {
                    IconButton(onClick = { viewModel.cargarProductos() }) {
                        Icon(imageVector = Icons.Filled.Refresh, contentDescription = "Recargar")
                    }
                    IconButton(onClick = { navController.navigate("mapa") }) {
                        Icon(imageVector = Icons.Filled.Map, contentDescription = "Ver Mapa")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { navController.navigate("agregar") }) {
                Icon(imageVector = Icons.Filled.Add, contentDescription = "Agregar producto")
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            items(
                key = { producto -> producto.id },
                items = viewModel.productos
            ) { producto ->
                ProductoCard(producto = producto)
            }
        }
    }
}