package com.example.marcajeprecios.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val EsquemaClaro = lightColorScheme(
    primary = VerdeSuper,
    onPrimary = Blanco,
    primaryContainer = VerdeClaro,
    onPrimaryContainer = VerdeOscuro,
    secondary = Naranjo,
    onSecondary = Blanco,
    secondaryContainer = NaranjoClaro,
    onSecondaryContainer = CafeOscuro,
    background = FondoClaro,
    surface = Blanco
)

private val EsquemaOscuro = darkColorScheme(
    primary = VerdeMenta,
    onPrimary = VerdeOscuro,
    primaryContainer = VerdeOscuro,
    onPrimaryContainer = VerdeClaro,
    secondary = NaranjoSuave,
    onSecondary = Negro,
    secondaryContainer = CafeOscuro,
    onSecondaryContainer = NaranjoClaro,
    background = FondoOscuro,
    surface = SuperficieOscura
)

@Composable
fun MarcajePreciosTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colores = if (darkTheme) EsquemaOscuro else EsquemaClaro

    MaterialTheme(
        colorScheme = colores,
        typography = Typography,
        content = content
    )
}