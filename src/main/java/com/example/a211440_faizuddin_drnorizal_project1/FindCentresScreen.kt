package com.example.a211440_faizuddin_drnorizal_project1

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun FindCentresScreen(
    userData: UserData,
    viewModel: EcoFindViewModel
) {
    var showAll by remember { mutableStateOf(false) }
    var visitedMessage by remember { mutableStateOf("") }

    val centres = sampleCentres
        .filter { showAll || userData.userState.isEmpty() || it.state == userData.userState }
        .sortedBy { it.distanceKm }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Find Centres 📍",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Text(
            text = if (userData.userState.isEmpty())
                "Select your state in Profile to see centres near you."
            else if (showAll) "Showing centres in all states."
            else "Showing centres in ${userData.userState}.",
            style = MaterialTheme.typography.bodyMedium
        )

        if (userData.userState.isNotEmpty()) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Show all states", modifier = Modifier.weight(1f))
                Switch(checked = showAll, onCheckedChange = { showAll = it })
            }
        }

        if (centres.isEmpty()) {
            Card(modifier = Modifier.fillMaxWidth()) {
                Text(
                    "No centres listed for ${userData.userState} yet. Turn on \"Show all states\".",
                    modifier = Modifier.padding(16.dp)
                )
            }
        }

        centres.forEach { centre ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(centre.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    if(userData.userState == centre.state){
                        Text("🟢  ${centre.distanceKm} km away")
                    }
                    else{
                        Text("🔴  Out of reach")
                    }
                    Text("📍  ${centre.state}")
                    Text("🕒  ${centre.hours}")
                    Spacer(Modifier.height(6.dp))
                    Button(onClick = {
                        viewModel.logVisit()
                        visitedMessage = "Visit to ${centre.name} recorded!"
                    }) {
                        Text("I visited this centre")
                    }
                }
            }
        }

        if (visitedMessage.isNotEmpty()) {
            Text("✅ $visitedMessage", color = MaterialTheme.colorScheme.primary)
        }
    }
}
