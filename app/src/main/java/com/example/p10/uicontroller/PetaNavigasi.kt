package com.example.p10.uicontroller

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.p10.uicontroller.route.DestinasiDetail
import com.example.p10.uicontroller.route.DestinasiEdit
import com.example.p10.uicontroller.route.DestinasiEntry
import com.example.p10.uicontroller.route.DestinasiHome
import com.example.p10.view.EditSiswaScreen
import com.example.p10.view.EntrySiswaScreen
import com.example.p10.view.HomeScreen

@Composable
fun DataSiswaApp(
    navController: NavHostController = rememberNavController(),
    modifier: Modifier = Modifier
) {
    HostNavigasi(navController = navController, modifier = modifier)
}
