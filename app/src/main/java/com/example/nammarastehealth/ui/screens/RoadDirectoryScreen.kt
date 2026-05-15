package com.example.nammarastehealth.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.nammarastehealth.backend.FirebaseRepository
import com.example.nammarastehealth.backend.Road

@Composable
fun RoadDirectoryScreen() {

    val repository = remember { FirebaseRepository() }

    var roads by remember { mutableStateOf(listOf<Road>()) }

    LaunchedEffect(Unit) {
        roads = repository.getRoads()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Road Directory",
            fontSize = 28.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        LazyColumn {
            items(roads) { road ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = road.roadName,
                            fontSize = 22.sp
                        )
                        Text(text = "Contractor: ${road.contractor}")
                        Text(text = "Health: ${road.health}")
                    }
                }
            }
        }
    }
}