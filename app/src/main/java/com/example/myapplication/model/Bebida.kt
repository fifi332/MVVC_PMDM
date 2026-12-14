package com.example.myapplication.model

// 'data class' crea automáticamente métodos útiles como equals(), hashCode(), toString() y copy().
// Representa cada producto disponible en la máquina.
data class Bebida(
    val nombre: String, // Nombre que verá el usuario (ej. "Capuchino")
    val precio: Double  // Precio en euros (ej. 2.00)
)

// Lista inmutable con el catálogo de productos de la máquina.
// Centralizarlo aquí facilita añadir o quitar cafés en el futuro sin tocar la interfaz.
val catalogoBebidas = listOf(
    Bebida("Café Solo", 1.50),
    Bebida("Capuchino", 2.00),
    Bebida("Café con Leche", 1.80)
)