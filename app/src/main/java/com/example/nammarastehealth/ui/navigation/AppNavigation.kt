package com.example.nammarastehealth.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Report
import androidx.compose.material.icons.filled.Route
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.nammarastehealth.ui.screens.DashboardScreen
import com.example.nammarastehealth.ui.screens.LoginScreen
import com.example.nammarastehealth.ui.screens.RoadDetailsScreen
import com.example.nammarastehealth.ui.screens.RoadDirectoryScreen
import com.example.nammarastehealth.ui.screens.ReportDamageScreen
import com.example.nammarastehealth.ui.screens.SuccessMapScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = false,
                    onClick = { navController.navigate("dashboard") },
                    icon = { Icon(Icons.Default.Dashboard, contentDescription = "Dashboard") },
                    label = { Text("Dashboard") }
                )

                NavigationBarItem(
                    selected = false,
                    onClick = { navController.navigate("road_directory") },
                    icon = { Icon(Icons.Default.Route, contentDescription = "Roads") },
                    label = { Text("Roads") }
                )

                NavigationBarItem(
                    selected = false,
                    onClick = { navController.navigate("report_damage") },
                    icon = { Icon(Icons.Default.Report, contentDescription = "Report") },
                    label = { Text("Report") }
                )

                NavigationBarItem(
                    selected = false,
                    onClick = { navController.navigate("success_map") },
                    icon = { Icon(Icons.Default.Map, contentDescription = "Map") },
                    label = { Text("Map") }
                )
            }
        }
    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = "login",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("login") {
                LoginScreen(navController)
            }

            composable("dashboard") {
                DashboardScreen(navController)
            }

            composable("road_directory") {
                RoadDirectoryScreen()
            }

            composable("road_details") {
                RoadDetailsScreen(navController)
            }

            composable("report_damage") {
                ReportDamageScreen(navController)
            }

            composable("success_map") {
                SuccessMapScreen(navController)
            }
        }
    }
}