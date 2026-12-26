package com.example.marcajeprecios

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AppMarcaje(modifier: Modifier = Modifier) {
    var pantalla by remember { mutableStateOf("escanear") }

    Column(modifier = modifier) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            BotonPestana(
                texto = "Escanear",
                seleccionado = pantalla == "escanear",
                onClick = { pantalla = "escanear" },
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(8.dp))
            BotonPestana(
                texto = "Productos",
                seleccionado = pantalla == "lista",
                onClick = { pantalla = "lista" },
                modifier = Modifier.weight(1f)
            )
        }

        if (pantalla == "escanear") {
            PantallaEscaneo()
        } else {
            PantallaLista()
        }
    }
}

@Composable
fun BotonPestana(
    texto: String,
    seleccionado: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    if (seleccionado) {
        Button(onClick = onClick, modifier = modifier) { Text(texto) }
    } else {
        OutlinedButton(onClick = onClick, modifier = modifier) { Text(texto) }
    }
}