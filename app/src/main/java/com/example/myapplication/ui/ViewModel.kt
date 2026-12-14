package com.example.myapplication.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.model.Bebida
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

// Hereda de ViewModel() para que los datos sobrevivan si el usuario gira el móvil o cambia de tema.
class CafeViewModel : ViewModel() {

    // _uiState es privado y mutable: SOLO el ViewModel puede cambiar los datos.
    private val _uiState = MutableStateFlow(CafeUiState())

    // uiState es público pero de solo lectura (StateFlow): la UI solo puede observarlo, nunca modificarlo directamente.
    val uiState: StateFlow<CafeUiState> = _uiState.asStateFlow()

    // Guarda la referencia de la corrutina que prepara el café para poder cancelarla si se pulsa "Limpiar".
    private var trabajoPreparacion: Job? = null

    // Se ejecuta cada vez que el usuario escribe o borra un carácter en el TextField.
    fun onDineroTextoChanged(nuevoTexto: String) {
        // .update modifica el estado de forma segura creando una copia con el nuevo texto.
        _uiState.update { it.copy(dineroTexto = nuevoTexto) }
    }

    // Se ejecuta al pulsar el botón "Insertar dinero".
    fun onInsertarDinero() {
        // Convierte comas en puntos y trata de pasarlo a número decimal (null si no es válido).
        val cantidad = _uiState.value.dineroTexto.replace(",", ".").toDoubleOrNull()

        if (cantidad != null && cantidad > 0) {
            _uiState.update { estadoActual ->
                val nuevoSaldo = estadoActual.saldo + cantidad
                // Actualiza saldo, vacía el campo de texto y muestra el nuevo total.
                estadoActual.copy(
                    saldo = nuevoSaldo,
                    dineroTexto = "",
                    mensaje = "Saldo: %.2f €".format(nuevoSaldo)
                )
            }
        } else {
            // Si escribió texto inválido o <= 0, solo actualiza el mensaje de error.
            _uiState.update { it.copy(mensaje = "Introduce una cantidad válida") }
        }
    }

    // Se ejecuta al pulsar cualquiera de los botones de bebidas.
    fun onComprarBebida(bebida: Bebida) {
        val estadoActual = _uiState.value

        // Comprueba si el saldo alcanza para pagar el precio de la bebida seleccionada.
        if (estadoActual.saldo >= bebida.precio) {
            val nuevoSaldo = estadoActual.saldo - bebida.precio

            // Descuenta el dinero y activa el estado 'preparando' para bloquear los botones.
            _uiState.update {
                it.copy(
                    saldo = nuevoSaldo,
                    preparando = true,
                    mensaje = "Preparando ${bebida.nombre}..."
                )
            }

            // Cancela cualquier preparación previa por seguridad y lanza una nueva corrutina.
            trabajoPreparacion?.cancel()
            // viewModelScope ejecuta el código en segundo plano ligado al ciclo de vida del ViewModel.
            trabajoPreparacion = viewModelScope.launch {
                delay(5000) // Espera 5 segundos sin congelar la pantalla
                _uiState.update {
                    it.copy(
                        preparando = false, // Vuelve a habilitar los botones
                        mensaje = "Café listo: ${bebida.nombre}"
                    )
                }
            }
        } else {
            _uiState.update { it.copy(mensaje = "Saldo insuficiente") }
        }
    }

    // Se ejecuta al pulsar el botón "Limpiar".
    fun onLimpiarMaquina() {
        trabajoPreparacion?.cancel()    // Detiene la cuenta atrás si había un café haciéndose
        _uiState.value = CafeUiState()   // Restaura todas las variables a sus valores iniciales
    }
}