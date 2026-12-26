package com.example.marcajeprecios

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.marcajeprecios.ui.theme.MarcajePreciosTheme
import com.google.mlkit.vision.codescanner.GmsBarcodeScanning

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MarcajePreciosTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PantallaEscaneo(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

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

    Column(modifier = modifier.padding(16.dp)) {
        Text(text = "Marcaje de precios", fontSize = 24.sp)

        Spacer(modifier = Modifier.height(16.dp))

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
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Escanear código")
        }

        Spacer(modifier = Modifier.height(24.dp))

        if (mensaje.isNotEmpty()) {
            Text(text = mensaje)
            Spacer(modifier = Modifier.height(8.dp))
        }

        if (codigoEscaneado.isNotEmpty()) {
            Text(text = "Código: $codigoEscaneado")
            Spacer(modifier = Modifier.height(8.dp))

            val producto = productoEncontrado

            if (producto != null && !editando) {
                Text(text = producto.nombre, fontSize = 20.sp)
                Text(text = producto.precioFormateado(), fontSize = 32.sp)

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = {
                        nombreFormulario = producto.nombre
                        precioFormulario = producto.precio.toString()
                        editando = true
                        mensaje = ""
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Editar producto")
                }

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedButton(
                    onClick = { confirmandoEliminar = true },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Eliminar producto")
                }
            } else {
                val titulo = if (producto == null) "Producto no encontrado. Agrégalo:" else "Editar producto:"
                Text(text = titulo, fontSize = 18.sp)

                Spacer(modifier = Modifier.height(8.dp))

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
                    label = { Text("Precio") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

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
                    Text("Guardar")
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

@Preview(showBackground = true)
@Composable
fun PantallaEscaneoPreview() {
    MarcajePreciosTheme {
        PantallaEscaneo()
    }
}