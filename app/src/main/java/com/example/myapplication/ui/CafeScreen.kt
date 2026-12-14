package com.example.myapplication.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplication.model.Bebida

// Composable contenedor (con estado): conecta la lógica del ViewModel con la vista visual.
@Composable
fun CafeScreen(
    viewModel: CafeViewModel = viewModel() // Obtiene o crea la instancia del ViewModel automáticamente
) {
    // Escucha el StateFlow del ViewModel. Cada vez que cambia, recompone (redibuja) la pantalla.
    val uiState by viewModel.uiState.collectAsState()

    // Pasa los datos actuales y las referencias a las funciones (::) al componente visual puro.
    CafeContent(
        uiState = uiState,
        onDineroTextoChanged = viewModel::onDineroTextoChanged,
        onInsertarDinero = viewModel::onInsertarDinero,
        onComprarBebida = viewModel::onComprarBebida,
        onLimpiarMaquina = viewModel::onLimpiarMaquina
    )
}

// Composable presentacional (sin estado / Stateless): no sabe nada del ViewModel.
// Solo recibe datos para pintar y avisa mediante lambdas cuando el usuario pulsa algo.
@Composable
fun CafeContent(
    uiState: CafeUiState,
    onDineroTextoChanged: (String) -> Unit,
    onInsertarDinero: () -> Unit,
    onComprarBebida: (Bebida) -> Unit,
    onLimpiarMaquina: () -> Unit
) {
    // Organiza todos los componentes en una columna vertical centrada.
    Column(
        modifier = Modifier
            .fillMaxSize()      // Ocupa toda la pantalla
            .padding(20.dp),    // Margen interior de 20dp
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(15.dp) // Separación de 15dp entre elementos
    ) {
        Text(
            text = "MÁQUINA DE CAFÉ",
            style = MaterialTheme.typography.headlineSmall // Estilo de título de Material 3
        )

        // Muestra el mensaje de estado actual proveniente de uiState
        Text(
            text = uiState.mensaje,
            modifier = Modifier.padding(12.dp)
        )

        // Formatea el saldo siempre con 2 decimales
        Text("Saldo: %.2f €".format(uiState.saldo))

        Text("Insertar dinero")

        // Campo de texto conectado al estado y al evento de cambio de texto
        TextField(
            value = uiState.dineroTexto,
            onValueChange = onDineroTextoChanged,
            label = { Text("Cuánto quieres añadir") },
            singleLine = true, // Evita saltos de línea al pulsar Enter
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal) // Abre teclado numérico
        )

        // Botón para confirmar el ingreso de dinero
        Button(
            onClick = onInsertarDinero,
            enabled = !uiState.preparando // Se desactiva mientras se prepara un café
        ) {
            Text("Insertar dinero")
        }

        Text("Elegir bebida")

        // Recorre la lista de bebidas del estado y crea un botón dinámico por cada una
        uiState.bebidas.forEach { bebida ->
            Button(
                onClick = { onComprarBebida(bebida) },
                enabled = !uiState.preparando
            ) {
                Text("${bebida.nombre} - %.2f €".format(bebida.precio))
            }
        }

        // Espacio extra antes del botón de reinicio
        Spacer(modifier = Modifier.height(8.dp))

        // Botón de limpieza con color secundario para diferenciarlo visualmente
        Button(
            onClick = onLimpiarMaquina,
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.secondary
            )
        ) {
            Text("Limpiar")
        }
    }
}

// Permite ver una vista previa en tiempo real en el panel "Split" o "Design" de Android Studio.
@Preview(showBackground = true)
@Composable
fun CafePreview() {
    MaterialTheme {
        // Pasamos datos simulados y acciones vacías {} para previsualizar el diseño sin lógica real
        CafeContent(
            uiState = CafeUiState(saldo = 3.50, mensaje = "Saldo: 3,50 €"),
            onDineroTextoChanged = {},
            onInsertarDinero = {},
            onComprarBebida = {},
            onLimpiarMaquina = {}
        )
    }
}