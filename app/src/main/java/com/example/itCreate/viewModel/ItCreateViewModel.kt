package com.example.itCreate.viewModel

import androidx.lifecycle.ViewModel
import com.example.itCreate.model.Carpeta
import com.example.itCreate.model.Tarjeta
import com.example.itCreate.model.TipoMultimedia
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ItCreateViewModel: ViewModel() {
    // Creamos la lista (de momento será estática) de TARJETAS: PRIVADA para para evitar modificaciones
    private val _listaTarjetas = MutableStateFlow(
        listOf(
            Tarjeta(
                id = 1,
                titulo = "Vlog de Viaje por la Costa 🎥",
                descripcion = "Vídeo en 4K",
                autor = "Stephani",
                tipo = TipoMultimedia.VID
            ),
            Tarjeta(
                id = 2,
                titulo = "Atardecer en la Playa 🌅",
                descripcion = "Animación GIF",
                autor = "Stephani",
                tipo = TipoMultimedia.GIF
            ),
            Tarjeta(
                id = 3,
                titulo = "Tutorial de Edición Rápida ✂️",
                descripcion = "Efectos y cortes",
                autor = "Stephani",
                tipo = TipoMultimedia.VID
            ),
            Tarjeta(
                id = 4,
                titulo = "Sesión de Retrato Urbano 🏙️",
                descripcion = "Fotografía callejera",
                autor = "Stephani",
                tipo = TipoMultimedia.IMG
            )
        )
    )

    // Creamos la lista (de momento será estática) de CARPETAS: PRIVADA para para evitar modificaciones
    // Centralizamos porque la estamos trabajando con un remember en GestionScreen
    private val _listaCarpetas = MutableStateFlow(
        listOf(
            Carpeta(id = 1, titulo = "Favoritos", descripcion = "Elementos guardados", tarjetasIds = listOf(1, 2)), //ids de ejemplo
            Carpeta(id = 2, titulo = "Creaciones", descripcion = "Contenido para crear"),
            Carpeta(id = 3, titulo = "Ideas", descripcion = "Borradores e inspiración")
        )
    )

    // Exponemos el flow con un StateFlow para que Compose lo observe y lo pinte en la pantalla
    val listaTarjetas: StateFlow<List<Tarjeta>> = _listaTarjetas.asStateFlow()
    val listaCarpetas: StateFlow<List<Carpeta>> = _listaCarpetas.asStateFlow()


    // CREATE -> nueva tarjeta
    fun agregarTarjeta(nuevaTarjeta: Tarjeta) {
        //maxOfOrNull -> devuelve el más alto o 0
        val nuevoId = (_listaTarjetas.value.maxOfOrNull { it.id } ?: 0) + 1
        _listaTarjetas.value += nuevaTarjeta.copy(id = nuevoId)
    }

    // READ -> buscar tarjeta
    fun obtenerTarjeta(id: Int): Tarjeta? {
        return _listaTarjetas.value.find { it.id == id }
    }

    // UPDATE -> actualizar tarjeta
    fun actualizarTarjeta(tarjetaActualizada: Tarjeta) {
        _listaTarjetas.value = _listaTarjetas.value.map { tarjetaActual ->
            if (tarjetaActual.id == tarjetaActualizada.id)
                tarjetaActualizada
            else
                tarjetaActual
        }
    }

    // DELETE -> eleiminar tarjeta por ID
    fun eliminarTarjeta(tarjetaId: Int) {
        _listaTarjetas.value = _listaTarjetas.value.filter {
            it.id != tarjetaId
        }
    }

    // CREATE CARPETAS para Gestion y Detalle
    fun agregarCarpeta(nombre: String, descripcion: String, tarjetaIdInicial: Int? = null) {
        val nuevoId = (_listaCarpetas.value.maxOfOrNull {it.id} ?: 0) + 1
        val idsIniciales =
            if (tarjetaIdInicial != null)
                listOf(tarjetaIdInicial)
            else
                emptyList()
        val nuevaCarpeta = Carpeta(
            id = nuevoId,
            titulo = nombre,
            descripcion = descripcion,
            tarjetasIds = idsIniciales
        )
        _listaCarpetas.value += nuevaCarpeta
    }

    // READ -> buscar carpetas
    fun obtenerCarpeta(id: Int): Carpeta? {
        return _listaCarpetas.value.find { it.id == id }
    }

}