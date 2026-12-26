package com.example.marcajeprecios

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.mlkit.vision.codescanner.GmsBarcodeScanning

@Composable
fun PantallaEscaneo(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val dao = remember { ProductoDAO(context) }

    var codigoEscaneado by remember { mutableStateOf("") }
    var productoEncontrado by remember { mutableStateOf<Producto?>(null) }
    var mensaje by remember { mutableStateOf("") }
    var editando by remember { mutableStateOf(false) }
    var confirmandoEliminar by remember { mutableStateOf(false) }

    var nombreFormulario by remember { mutableStateOf("") }
    var precioFormulario by remember { mutableStateOf("") }

    Column(modifier = modifier.padding(horizontal = 16.dp)) {
        Text(
            text = "Apunta la cámara al código de barras de un producto",
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
                val escaner = GmsBarcodeScanning.getClient(context)
                escaner.startScan()
                    .addOnSuccessListener { codigo ->
                        codigoEscaneado = codigo.rawValue ?: ""
                        productoEncontrado = dao.buscarPorCodigo(codigoEscaneado)
                        nombreFormulario = ""
                        precioFormulario = ""
                        editando = false
                        mensaje = ""
                    }
                    .addOnFailureListener {
                        mensaje = "No se pudo abrir el escáner. Intenta de nuevo en unos segundos."
                    }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp)
        ) {
            Text(text = "📷  Escanear código", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(20.dp))

        if (mensaje.isNotEmpty()) {
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = mensaje,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.padding(12.dp)
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
        }

        if (codigoEscaneado.isNotEmpty()) {
            val producto = productoEncontrado

            if (producto != null && !editando) {
                EtiquetaPrecio(producto = producto)

                Spacer(modifier = Modifier.height(16.dp))

                Row(modifier = Modifier.fillMaxWidth()) {
                    Button(
                        onClick = {
                            nombreFormulario = producto.nombre
                            precioFormulario = producto.precio.toString()
                            editando = true
                            mensaje = ""
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("✏️ Editar")
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    OutlinedButton(
                        onClick = { confirmandoEliminar = true },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("🗑️ Eliminar")
                    }
                }
            } else {
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        val titulo = if (producto == null) "Producto nuevo" else "Editar producto"
                        Text(text = titulo, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        Text(
                            text = "Código: $codigoEscaneado",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        OutlinedTextField(
                            value = nombreFormulario,
                            onValueChange = { nombreFormulario = it },
                            label = { Text("Nombre del producto") },
                            modifier = Modifier.fillMaxWidth()
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        OutlinedTextField(
                            value = precioFormulario,
                            onValueChange = { precioFormulario = it },
                            label = { Text("Precio (sin puntos)") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier.fillMaxWidth()
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Button(
                            onClick = {
                                val precio = precioFormulario.toIntOrNull()
                                if (nombreFormulario.isBlank() || precio == null) {
                                    mensaje = "Escribe un nombre y un precio válido."
                                } else {
                                    val datos = Producto(codigoEscaneado, nombreFormulario.trim(), precio)
                                    val ok = if (producto == null) dao.insertar(datos) else dao.actualizar(datos)
                                    if (ok) {
                                        productoEncontrado = datos
                                        mensaje = if (producto == null) "Producto guardado ✅" else "Cambios guardados ✅"
                                        editando = false
                                    } else {
                                        mensaje = "No se pudo guardar."
                                    }
                                }
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("💾 Guardar")
                        }

                        if (editando) {
                            Spacer(modifier = Modifier.height(8.dp))
                            OutlinedButton(
                                onClick = {
                                    editando = false
                                    mensaje = ""
                                },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("Cancelar")
                            }
                        }
                    }
                }
            }
        }

        if (confirmandoEliminar) {
            AlertDialog(
                onDismissRequest = { confirmandoEliminar = false },
                title = { Text("Eliminar producto") },
                text = { Text("¿Seguro que quieres eliminar este producto?") },
                confirmButton = {
                    TextButton(
                        onClick = {
                            if (dao.eliminar(codigoEscaneado)) {
                                productoEncontrado = null
                                codigoEscaneado = ""
                                mensaje = "Producto eliminado 🗑️"
                            } else {
                                mensaje = "No se pudo eliminar."
                            }
                            confirmandoEliminar = false
                        }
                    ) {
                        Text("Eliminar")
                    }
                },
                dismissButton = {
                    TextButton(onClick = { confirmandoEliminar = false }) {
                        Text("Cancelar")
                    }
                }
            )
        }
    }
}

@Composable
fun EtiquetaPrecio(producto: Producto) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = producto.nombre.uppercase(),
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSecondaryContainer
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = producto.precioFormateado(),
                fontSize = 48.sp,
                fontWeight = FontWeight.Black,
                color = MaterialTheme.colorScheme.secondary
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = producto.codigoBarras,
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSecondaryContainer
            )
        }
    }
}

