package com.example.marcajeprecios

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.marcajeprecios.ui.theme.MarcajePreciosTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MarcajePreciosTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ListaProductos(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun ListaProductos(modifier: Modifier = Modifier) {
    val productos = listOf(
        Producto("7801234567890", "Arroz grado 1, 1 kg", 1290),
        Producto("7809876543210", "Aceite maravilla, 1 L", 2490),
        Producto("7801111222333", "Leche entera, 1 L", 990)
    )

    Column(modifier = modifier.padding(16.dp)) {
        Text(text = "Productos", fontSize = 24.sp)

        Spacer(modifier = Modifier.height(16.dp))

        for (producto in productos) {
            Text(text = producto.nombre, fontSize = 18.sp)
            Text(text = "Precio: ${producto.precioFormateado()}")
            Text(text = "Código: ${producto.codigoBarras}")
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ListaProductosPreview() {
    MarcajePreciosTheme {
        ListaProductos()
    }
}