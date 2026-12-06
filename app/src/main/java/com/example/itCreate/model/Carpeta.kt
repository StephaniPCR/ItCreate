package com.example.itCreate.model

import com.example.itCreate.R

data class Carpeta(
    val id: Int,
    val titulo: String,
    val descripcion: String,
    val imagenRes: Int = R.drawable.image_mockup
)


object Rutas {
    const val REGISTRO = "registro"
    const val LOGIN = "login"
    fun detalleConId(id: Long) = "detalle/${id}"
}