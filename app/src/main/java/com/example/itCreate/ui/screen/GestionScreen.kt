package com.example.itCreate.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.itCreate.model.Carpeta
import com.example.itCreate.ui.components.CarpetaCard
import com.example.itCreate.ui.components.CrearCarpetaDialog

@Composable
fun GestionScreen(
    carpetas: List<Carpeta>,
    onCrearCarpeta: (String, String) -> Unit,
    modifier: Modifier = Modifier,
    onCarpetaClick: (String) -> Unit = {},
) {
    var mostrarDialogo by remember { mutableStateOf(false) }

    Box(
        modifier = modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(carpetas) { carpeta ->
                    CarpetaCard(
                        carpeta = carpeta,
                        onClick = { onCarpetaClick(carpeta.titulo) }
                    )
                }
            }
        }

        FloatingActionButton(
             onClick = { mostrarDialogo = true }, // Al pulsar, encendemos el interruptor
             modifier = Modifier
                 .align(Alignment.BottomEnd)
                 .padding(16.dp),
             containerColor = MaterialTheme.colorScheme.primary
        ) {
            Icon(
               imageVector = Icons.Default.Add,
               contentDescription = "Crear nueva carpeta"
            )
        }
        if (mostrarDialogo) {
            CrearCarpetaDialog(
                onDismiss = { mostrarDialogo = false },
                onCrearCarpeta = { nombreNuevo, descripcionNueva ->
                    onCrearCarpeta(nombreNuevo, descripcionNueva) // Llamo al callback
                    mostrarDialogo = false
                }
            )
        }
    }
}
