package com.example.itCreate.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.itCreate.model.Tarjeta
import com.example.itCreate.model.TipoMultimedia.GIF
import com.example.itCreate.model.TipoMultimedia.IMG
import com.example.itCreate.model.TipoMultimedia.VID
import com.example.itCreate.ui.components.TarjetaCard

@Composable
fun HomeScreen(
    tarjetas: List<Tarjeta>, // Recibe la lista viva
    onItemClick: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(tarjetas) { tarjeta ->
                TarjetaCard(
                    tarjeta = tarjeta,
                    onClick = { onItemClick(tarjeta.id.toLong()) },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}
