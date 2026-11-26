package com.example.mydatasiswa.uicontroller.route

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.mydatasiswa.uicontroller.view.EntrySiswaScreen
import com.example.mydatasiswa.uicontroller.view.HalamanDetail
import com.example.mydatasiswa.uicontroller.view.HalamanEdit


import com.example.mydatasiswa.uicontroller.view.HomeScreen

@Composable
fun DataSiswaApp(
    navController: NavHostController = rememberNavController(),
    modifier: Modifier = Modifier,
){
    HostNavigasi(navController = navController, modifier = modifier)
}

@Composable
fun HostNavigasi(
    navController: NavHostController,
    modifier: Modifier = Modifier,
){
    NavHost(
        navController = navController,
        startDestination = DestinasiHome.route,
        modifier = modifier,
    ){
        composable(DestinasiHome.route) {
            HomeScreen(
                navigateToItemEntry = {
                    navController.navigate(DestinasiEntry.route)
                },
                onSiswaClick = { id ->
                    navController.navigate("${DestinasiDetail.route}/$id")
                },
            )
        }
        composable(DestinasiEntry.route){
            EntrySiswaScreen(
                navigateBack = {
                    navController.popBackStack()
                },
            )
        }
        composable(
            route = DestinasiDetail.routeWithArgs,
            arguments = listOf(navArgument(DestinasiDetail.idSiswa) { type = NavType.IntType }),
        ) {
            HalamanDetail(
                navigateBack = { navController.navigateUp() },
                onEditClick = { id ->
                    navController.navigate("${DestinasiEdit.route}/$id")
                },
            )
        }
        composable(
            route = DestinasiEdit.routeWithArgs,
            arguments = listOf(navArgument(DestinasiEdit.idSiswa) { type = NavType.IntType }),
        ) {
            HalamanEdit(
                navigateBack = { navController.navigateUp() },
                onNavigateUp = { navController.navigateUp() },
            )
        }
    }
}
