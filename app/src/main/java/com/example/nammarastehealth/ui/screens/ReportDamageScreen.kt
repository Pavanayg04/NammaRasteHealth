package com.example.nammarastehealth.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.nammarastehealth.backend.DamageReport
import com.example.nammarastehealth.backend.FirebaseRepository
import kotlinx.coroutines.launch

@Composable
fun ReportDamageScreen(navController: NavController) {

    val repository = remember { FirebaseRepository() }
    val scope = rememberCoroutineScope()

    var description by remember { mutableStateOf("") }
    var roadName by remember { mutableStateOf("") }
    var statusMessage by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Report Damage",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = roadName,
            onValueChange = { roadName = it },
            label = { Text("Road Name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = { Text("Describe the Issue") },
            modifier = Modifier
                .fillMaxWidth()
                .height(140.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))

        if (statusMessage.isNotEmpty()) {
            Text(
                text = statusMessage,
                color = MaterialTheme.colorScheme.primary,
                fontSize = 14.sp
            )
            Spacer(modifier = Modifier.height(8.dp))
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Button(
                onClick = { navController.popBackStack() }
            ) {
                Text("Back")
            }

            Button(
                onClick = {
                    scope.launch {
                        val report = DamageReport(
                            roadName = roadName,
                            description = description
                        )
                        repository.addDamageReport(report)
                        statusMessage = "Report submitted!"
                        navController.navigate("success_map")
                    }
                },
                enabled = description.isNotBlank() && roadName.isNotBlank()
            ) {
                Text("Submit Report")
            }
        }
    }
}