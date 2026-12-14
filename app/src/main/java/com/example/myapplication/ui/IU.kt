package com.example.myapplication.ui

import com.example.myapplication.model.Bebida
import com.example.myapplication.model.catalogoBebidas

// Representa la "fotografía" exacta de lo que debe mostrar la pantalla en cada momento.
// Al tener valores por defecto, crear 'CafeUiState()' genera automáticamente el estado inicial de la máquina.
data class CafeUiState(
    val saldo: Double = 0.0,                        // Dinero acumulado actual
    val preparando: Boolean = false,                // true = bloquea botones mientras sale el café
    val mensaje: String = "Máquina lista",          // Texto informativo superior
    val dineroTexto: String = "",                   // Contenido actual de la caja de texto
    val bebidas: List<Bebida> = catalogoBebidas     // Lista de botones de bebida a dibujar
)