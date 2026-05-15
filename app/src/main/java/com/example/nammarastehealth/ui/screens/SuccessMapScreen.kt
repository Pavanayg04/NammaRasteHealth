package com.example.nammarastehealth.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.nammarastehealth.backend.DamageReport
import com.example.nammarastehealth.backend.FirebaseRepository
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.rememberCameraPositionState

@Composable
fun SuccessMapScreen(navController: NavController) {

    val repository = remember { FirebaseRepository() }

    var reports by remember { mutableStateOf(listOf<DamageReport>()) }
    var isLoading by remember { mutableStateOf(true) }

    // Bangalore center location
    val bangalore = LatLng(12.9716, 77.5946)

    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(bangalore, 12f)
    }

    // Fixed locations for each road
    val roadLocations = mapOf(
        "MG Road" to LatLng(12.9756, 77.6097),
        "Brigade Road" to LatLng(12.9716, 77.6066),
        "Hosur Road" to LatLng(12.9279, 77.6271),
        "Residency Road" to LatLng(12.9741, 77.6107)
    )

    LaunchedEffect(Unit) {
        reports = repository.getDamageReports()
        isLoading = false
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Damage Reports",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "All submitted road damage reports",
            fontSize = 14.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(16.dp))

        // ✅ REAL GOOGLE MAP
        GoogleMap(
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp),
            cameraPositionState = cameraPositionState
        ) {
            reports.forEach { report ->
                val location = roadLocations[report.roadName] ?: bangalore
                Marker(
                    state = MarkerState(position = location),
                    title = report.roadName,
                    snippet = report.description
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { navController.navigate("dashboard") },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Back to Dashboard")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Recent Reports (${reports.size})",
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        if (isLoading) {
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else if (reports.isEmpty()) {
            Text(
                text = "No damage reports yet.",
                color = Color.Gray,
                fontSize = 14.sp
            )
        } else {
            LazyColumn {
                items(reports) { report ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = report.roadName,
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = report.description,
                                fontSize = 14.sp,
                                color = Color.DarkGray
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Reported at: ${
                                    java.text.SimpleDateFormat(
                                        "dd MMM yyyy, hh:mm a",
                                        java.util.Locale.getDefault()
                                    ).format(java.util.Date(report.timestamp))
                                }",
                                fontSize = 12.sp,
                                color = Color.Gray
                            )
                        }
                    }
                }
            }
        }
    }
}