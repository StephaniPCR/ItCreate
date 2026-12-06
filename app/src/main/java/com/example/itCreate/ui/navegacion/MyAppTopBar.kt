package com.example.itCreate.ui.navegacion

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyAppTopBar(navController: NavHostController) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val title = when (currentRoute) {
        Rutas.HOME -> "ItCreate"
        Rutas.GESTION -> "Colecciones"
        Rutas.PERFIL -> "Perfil"
        Rutas.DETALLE -> "Detalle"
        Rutas.CARPETA_DETALLE -> "Contenido de Carpeta"
        Rutas.SUBIR -> "Nueva Publicación"
        Rutas.EDITAR -> "Editar Publicación"
        else -> "ItCreate"
    }

    //La flecha de "volver atrás" en el Login, Registro y Home no se muestra
    val showBackButton = currentRoute != Rutas.HOME && currentRoute != Rutas.LOGIN && currentRoute != Rutas.REGISTRO

    TopAppBar(
        title = { Text(title, style = MaterialTheme.typography.headlineLarge) },
        navigationIcon = {
            if (showBackButton) {
                IconButton(onClick = {
                    navController.popBackStack()
                }) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Volver atrás"
                    )
                }
            }
        },
        actions = {
            if (currentRoute == Rutas.HOME) { //Sólo puedes subir contenido desde Home
                IconButton(onClick = {
                    navController.navigate(Rutas.SUBIR)
                }) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Subir nuevo contenido"
                    )
                }
            }
        }


    )
}