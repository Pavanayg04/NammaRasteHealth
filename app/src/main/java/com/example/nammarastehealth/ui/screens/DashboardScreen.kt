package com.example.nammarastehealth.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.nammarastehealth.backend.FirebaseRepository
import com.example.nammarastehealth.backend.Road

@Composable
fun DashboardScreen(navController: NavController) {

    val repository = remember { FirebaseRepository() }

    var searchText by remember { mutableStateOf("") }
    var roads by remember { mutableStateOf(listOf<Road>()) }
    var isLoading by remember { mutableStateOf(true) }

    LaunchedEffect(Unit) {
        roads = repository.getRoads()
        isLoading = false
    }

    // Real counts from Firebase
    val totalRoads = roads.size
    val healthyRoads = roads.count { it.health >= 70 }
    val damagedRoads = roads.count { it.health < 70 }

    // Search filter
    val filteredRoads = roads.filter {
        it.roadName.contains(searchText, ignoreCase = true)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5))
            .padding(16.dp)
    ) {

        Text(
            text = "Namma-Raste Health",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "Infrastructure Monitoring System",
            color = Color.Gray,
            fontSize = 16.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = searchText,
            onValueChange = { searchText = it },
            label = { Text("Search Roads") },
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))

        if (isLoading) {
            CircularProgressIndicator()
        } else {
            StatsCard(
                title = "Total Roads",
                value = totalRoads.toString(),
                color = Color(0xFFE3F2FD),
                icon = {
                    Icon(Icons.Default.Home, contentDescription = null)
                }
            )

            StatsCard(
                title = "Healthy Roads",
                value = healthyRoads.toString(),
                color = Color(0xFFC8E6C9),
                icon = {
                    Icon(Icons.Default.CheckCircle, contentDescription = null)
                }
            )

            StatsCard(
                title = "Damaged Roads",
                value = damagedRoads.toString(),
                color = Color(0xFFFFCDD2),
                icon = {
                    Icon(Icons.Default.Warning, contentDescription = null)
                }
            )

            // Show search results if searching
            if (searchText.isNotEmpty()) {
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "Search Results (${filteredRoads.size})",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
                filteredRoads.forEach { road ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = road.roadName,
                                fontWeight = FontWeight.Bold
                            )
                            Text(text = "Contractor: ${road.contractor}")
                            Text(text = "Health: ${road.health}%")
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(onClick = { navController.navigate("road_directory") }) {
                Text("Roads")
            }
            Button(onClick = { navController.navigate("report_damage") }) {
                Text("Report")
            }
            Button(onClick = { navController.navigate("success_map") }) {
                Text("Map")
            }
        }
    }
}

@Composable
fun StatsCard(
    title: String,
    value: String,
    color: Color,
    icon: @Composable () -> Unit
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {
        Row(
            modifier = Modifier
                .background(color)
                .fillMaxWidth()
                .padding(24.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row {
                icon()
                Spacer(modifier = Modifier.width(12.dp))
                Text(text = title, fontSize = 18.sp)
            }
            Text(
                text = value,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp
            )
        }
    }
}