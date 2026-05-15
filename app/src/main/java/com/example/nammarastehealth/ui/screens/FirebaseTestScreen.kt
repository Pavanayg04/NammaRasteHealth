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
import kotlinx.coroutines.launch

@Composable
fun FirebaseTestScreen() {

    val repository = remember {
        FirebaseRepository()
    }

    val scope = rememberCoroutineScope()

    var roads by remember {
        mutableStateOf(listOf<Road>())
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        Text(
            text = "Firebase Backend Test",
            fontSize = 28.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {

                scope.launch {

                    val road = Road(
                        roadName = "MG Road",
                        contractor = "ABC Contractor",
                        health = 90
                    )

                    repository.addRoad(road)
                }
            }
        ) {

            Text("Add Road")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {

                scope.launch {

                    roads = repository.getRoads()
                }
            }
        ) {

            Text("Fetch Roads")
        }

        Spacer(modifier = Modifier.height(24.dp))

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
                            fontSize = 20.sp
                        )

                        Text(
                            text = "Contractor: ${road.contractor}"
                        )

                        Text(
                            text = "Health: ${road.health}"
                        )
                    }
                }
            }
        }
    }
}