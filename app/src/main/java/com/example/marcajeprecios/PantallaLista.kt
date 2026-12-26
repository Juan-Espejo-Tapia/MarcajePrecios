package com.example.marcajeprecios

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun PantallaLista(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val dao = remember { ProductoDAO(context) }

    var productos by remember { mutableStateOf(dao.listarTodos()) }
    var productoAEliminar by remember { mutableStateOf<Producto?>(null) }

    Column(modifier = modifier.padding(16.dp)) {
        Text(text = "Productos guardados (${productos.size})", fontSize = 24.sp)

        Spacer(modifier = Modifier.height(16.dp))

        if (productos.isEmpty()) {
            Text(text = "Todavía no hay productos. Escanea uno para agregarlo.")
        }

        LazyColumn {
            items(productos) { producto ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(text = producto.nombre, fontSize = 18.sp)
                        Text(text = producto.precioFormateado(), fontSize = 22.sp)
                        Text(text = "Código: ${producto.codigoBarras}", fontSize = 12.sp)
                        TextButton(onClick = { productoAEliminar = producto }) {
                            Text("Eliminar")
                        }
                    }
                }
            }
        }
    }

    val aEliminar = productoAEliminar
    if (aEliminar != null) {
        AlertDialog(
            onDismissRequest = { productoAEliminar = null },
            title = { Text("Eliminar producto") },
            text = { Text("¿Seguro que quieres eliminar ${aEliminar.nombre}?") },
            confirmButton = {
                TextButton(
                    onClick = {
                        dao.eliminar(aEliminar.codigoBarras)
                        productos = dao.listarTodos()
                        productoAEliminar = null
                    }
                ) {
                    Text("Eliminar")
                }
            },
            dismissButton = {
                TextButton(onClick = { productoAEliminar = null }) {
                    Text("Cancelar")
                }
            }
        )
    }
}

