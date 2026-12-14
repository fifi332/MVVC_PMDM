package com.example.myapplication.ui

import android.os.Handler
import android.os.Looper
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.myapplication.model.Bebida

class CafeViewModel : ViewModel() {

    // Estado simple usando mutableStateOf
    var uiState by mutableStateOf(CafeUiState())
        private set

    // Herramienta básica de Android para programar algo con retraso
    private val handler = Handler(Looper.getMainLooper())

    fun onDineroTextoChanged(nuevoTexto: String) {
        uiState = uiState.copy(dineroTexto = nuevoTexto)
    }

    fun onInsertarDinero() {
        val cantidad = uiState.dineroTexto.replace(",", ".").toDoubleOrNull()

        if (cantidad != null && cantidad > 0) {
            val nuevoSaldo = uiState.saldo + cantidad
            uiState = uiState.copy(
                saldo = nuevoSaldo,
                dineroTexto = "",
                mensaje = "Saldo: %.2f €".format(nuevoSaldo)
            )
        } else {
            uiState = uiState.copy(mensaje = "Introduce una cantidad válida")
        }
    }

    fun onComprarBebida(bebida: Bebida) {
        if (uiState.saldo >= bebida.precio) {
            val nuevoSaldo = uiState.saldo - bebida.precio

            uiState = uiState.copy(
                saldo = nuevoSaldo,
                preparando = true,
                mensaje = "Preparando ${bebida.nombre}..."
            )

            // Ejecuta esto después de 5000 ms (5 segundos)
            handler.postDelayed({
                uiState = uiState.copy(
                    preparando = false,
                    mensaje = "Café listo: ${bebida.nombre}"
                )
            }, 5000)

        } else {
            uiState = uiState.copy(mensaje = "Saldo insuficiente")
        }
    }

    fun onLimpiarMaquina() {
        // Cancela cualquier espera pendiente de los 5 segundos
        handler.removeCallbacksAndMessages(null)
        uiState = CafeUiState()
    }
}