package com.example.itCreate.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.itCreate.model.Carpeta
import com.example.itCreate.model.Tarjeta
import com.example.itCreate.ui.components.TarjetaCard

@Composable
fun CarpetaDetalleScreen(
    carpeta: Carpeta,
    tarjetas: List<Tarjeta>,
    onItemClick: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Cabecera con el título y la descripción de la carpeta
        Text(
            text = carpeta.titulo,
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )

        Text(
            text = carpeta.descripcion,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.secondary
        )

        HorizontalDivider()

        // Comprobamos si la carpeta está vacía o tiene tarjetas guardadas
        if (tarjetas.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Carpeta vacía",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )
            }
        } else {
            // Reutilizamos exactamente el mismo grid que en HomeScreen
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(tarjetas, key = { it.id }) { tarjeta ->
                    TarjetaCard(
                        tarjeta = tarjeta,
                        onClick = { onItemClick(tarjeta.id.toLong()) },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }
}