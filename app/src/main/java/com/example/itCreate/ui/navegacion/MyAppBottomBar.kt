package com.example.itCreate.ui.navegacion

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState

@Composable
fun MyAppBottomBar(navController: NavHostController) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    NavigationBar {
        NavigationBarItem(
            selected = currentRoute == Rutas.HOME,
            onClick = {
                if (currentRoute != Rutas.HOME) {
                    navController.navigate(Rutas.HOME) {
                        popUpTo(Rutas.HOME) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            },
            icon = {
                Icon(
                    imageVector = Icons.Default.Home,
                    contentDescription = "Home"
                )
            },
        )

        NavigationBarItem(
            selected = currentRoute == Rutas.GESTION,
            onClick = {
                if (currentRoute != Rutas.GESTION) {
                    navController.navigate(Rutas.GESTION) {
                        popUpTo(Rutas.HOME) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            },
            icon = {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.List, // Icons.list
                    contentDescription = "Gestión"
                )
            },
        )

        NavigationBarItem(
            selected = currentRoute == Rutas.PERFIL,
            onClick = {
                if (currentRoute != Rutas.PERFIL) {
                    navController.navigate(Rutas.PERFIL) {
                        popUpTo(Rutas.HOME) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            },
            icon = {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "Perfil"
                )
            },
        )
    }
}
