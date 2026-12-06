package com.example.itCreate.ui.navegacion

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.itCreate.ui.screen.*
import com.example.itCreate.viewModel.ItCreateViewModel

object Rutas {
    const val REGISTRO = "registro"
    const val LOGIN = "login"
    const val HOME = "home"
    const val DETALLE = "detalle/{tarjetaId}"
    fun detalleConId(id: Long) = "detalle/${id}"
    const val GESTION = "gestion" //Gestión de carpetas personalizadas
    const val CARPETA_DETALLE ="carpeta/{carpetaId}"
    fun carpetaConId(id: Int) = "carpeta/$id"
    const val PERFIL = "perfil"
    const val SUBIR = "subir_contenido"
    const val EDITAR = "editar/{tarjetaId}"
    fun editarConId(id: Int) = "editar/$id"
}

@Composable
fun AppNavHost (
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    // Lista multimedia con viewModel
    val viewModel: ItCreateViewModel = viewModel()
    val listaTarjetas by viewModel.listaTarjetas.collectAsStateWithLifecycle()
    val listaCarpetas by viewModel.listaCarpetas.collectAsStateWithLifecycle()

    NavHost(
        navController = navController,
        startDestination = Rutas.LOGIN,
        modifier = modifier
    ) {


        composable(Rutas.LOGIN) {
            LoginScreen(
                onLoginClick = {
                    navController.navigate(Rutas.HOME) {
                        popUpTo(Rutas.LOGIN) { inclusive = true }
                    }
                },
                onRegistroClick = {
                    navController.navigate(Rutas.REGISTRO)
                }
            )
        }

        composable(Rutas.REGISTRO) {
            RegistroFormScreen(
                onCancelarClick = {
                    navController.popBackStack()
                },
                onRegistroExitoso = {
                    navController.popBackStack()
                }
            )
        }

        composable(Rutas.HOME) {
            HomeScreen(
                tarjetas = listaTarjetas, // La lista de tarjetas AppNavHost
                onItemClick = { multimediaId ->
                    navController.navigate(Rutas.detalleConId(multimediaId))
                }
            )
        }

        composable(route = Rutas.DETALLE) { backStackEntry ->
            val idString = backStackEntry.arguments?.getString("tarjetaId") // Extraemos el argumento
            val tarjetaId = idString?.toLongOrNull() ?: 1L // Convertimos a Long
            val tarjetaSeleccionada = listaTarjetas.find { it.id.toLong() == tarjetaId }
            if (tarjetaSeleccionada != null) {
                DetalleScreen(
                    tarjeta = tarjetaSeleccionada,
                    onEditarClick = {
                        navController.navigate(Rutas.editarConId(tarjetaSeleccionada.id))
                    },
                    onEliminarClick = {
                        viewModel.eliminarTarjeta(tarjetaSeleccionada.id)
                        navController.popBackStack()
                    },
                    onCrearCarpeta = { nombre, descripcion ->
                        viewModel.agregarCarpeta(nombre, descripcion, tarjetaIdInicial = tarjetaSeleccionada.id)
                    }
                )
            }
        }

        composable(Rutas.SUBIR) {
            CrearContenidoScreen(
                onCancelarClick = {
                    navController.popBackStack() // Vuelve atrás si cancela
                },
                onGuardarClick = { nuevaTarjeta ->
                    viewModel.agregarTarjeta(nuevaTarjeta)
                    navController.popBackStack() // Después de guardar vuelve atrás
                }
            )
        }

        composable(Rutas.GESTION) {
            GestionScreen(
                carpetas = listaCarpetas,
                onCrearCarpeta = { nombre, descripcion ->
                    viewModel.agregarCarpeta(nombre, descripcion)
                },
                onCarpetaClick = { carpetaId ->
                    navController.navigate(Rutas.carpetaConId(carpetaId))
                }
            )
        }

        composable(Rutas.CARPETA_DETALLE) { backStackEntry ->
            val id = backStackEntry.arguments?.getString("carpetaId")?.toIntOrNull()
            val carpeta = id?.let {
                viewModel.obtenerCarpeta(it)
            }
            if (carpeta != null) {
                val tarjetasCarpeta = listaTarjetas.filter {
                    it.id in carpeta.tarjetasIds
                }
                CarpetaDetalleScreen(
                    carpeta = carpeta,
                    tarjetas = tarjetasCarpeta,
                    onItemClick = { tarjetaId ->
                        navController.navigate(Rutas.detalleConId(tarjetaId))
                    }
                )
            }
        }

        composable(Rutas.PERFIL) {
            PerfilScreen(
                onCerrarSesionClick = {
                    navController.navigate(Rutas.LOGIN) {
                        popUpTo(0) { inclusive = true } // Borra el historial
                    }
                }
            )
        }

        composable(Rutas.EDITAR) {
            backStackEntry ->
            val id = backStackEntry.arguments?.getString("tarjetaId")?.toIntOrNull()
            val tarjetaEditar = id?.let { viewModel.obtenerTarjeta(it) }
            CrearContenidoScreen(
                tarjetaInicial = tarjetaEditar,
                onCancelarClick = { navController.popBackStack() },
                onGuardarClick = { tarjetaActualizada ->
                    viewModel.actualizarTarjeta(tarjetaActualizada)
                    navController.popBackStack()
                }
            )
        }
    }
}
