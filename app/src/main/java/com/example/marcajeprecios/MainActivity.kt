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
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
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

val productos = listOf(
    Producto("7801234567890", "Arroz grado 1, 1 kg", 1290),
Producto("7809876543210", "Aceite maravilla, 1 L", 2490),
Producto("7801111222333", "Leche entera, 1 L", 990),
Producto("7759307541824", "Mentholatum", 1990)
)


@Composable
fun PantallaEscaneo(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    var codigoEscaneado by remember { mutableStateOf("") }
    var mensajeError by remember { mutableStateOf("") }

    val productoEncontrado = productos.find { it.codigoBarras == codigoEscaneado }

    Column(modifier = modifier.padding(16.dp)) {
        Text(text = "Marcaje de precios", fontSize = 24.sp)

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                val escaner = GmsBarcodeScanning.getClient(context)
                escaner.startScan()
                    .addOnSuccessListener { codigo ->
                        codigoEscaneado = codigo.rawValue ?: ""
                        mensajeError = ""
                    }
                    .addOnFailureListener {
                        mensajeError = "No se pudo abrir el escáner. Intenta de nuevo en unos segundos."
                    }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Escanear código")
        }

        Spacer(modifier = Modifier.height(24.dp))

        if (mensajeError.isNotEmpty()) {
            Text(text = mensajeError)
        }

        if (codigoEscaneado.isNotEmpty()) {
            Text(text = "Código: $codigoEscaneado")
            Spacer(modifier = Modifier.height(8.dp))

            if (productoEncontrado != null) {
                Text(text = productoEncontrado.nombre, fontSize = 20.sp)
                Text(text = productoEncontrado.precioFormateado(), fontSize = 32.sp)
            } else {
                Text(text = "Producto no encontrado", fontSize = 20.sp)
            }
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