package com.example.a211440_faizuddin_drnorizal_project1

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun ReportIssueScreen(viewModel: EcoFindViewModel) {

    val issueTypes = listOf("Overflowing bin", "Illegal dumping", "Litter", "Broken facility")

    var type by remember { mutableStateOf(issueTypes[0]) }
    var location by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }
    var submitted by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Report an Issue 📣",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = "Help keep the city clean by reporting problems you see.",
            style = MaterialTheme.typography.bodyMedium
        )

        Text("Issue type", style = MaterialTheme.typography.titleMedium)
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            issueTypes.forEach { option ->
                FilterChip(
                    selected = type == option,
                    onClick = { type = option },
                    label = { Text(option) }
                )
            }
        }

        OutlinedTextField(
            value = location,
            onValueChange = { location = it; submitted = false; error = "" },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Location") },
            placeholder = { Text("e.g. Jalan Universiti, near the bus stop") },
            singleLine = true
        )

        OutlinedTextField(
            value = description,
            onValueChange = { description = it; submitted = false; error = "" },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Description") },
            minLines = 3
        )

        if (error.isNotEmpty()) {
            Text(error, color = MaterialTheme.colorScheme.error)
        }

        Button(
            onClick = {
                if (location.isBlank() || description.isBlank()) {
                    error = "Please fill in the location and description."
                } else {
                    viewModel.addReport(IssueReport(type, location.trim(), description.trim()))
                    location = ""
                    description = ""
                    submitted = true
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Submit Report")
        }

        if (submitted) {
            Text("✅ Thank you! Your report was submitted.", color = MaterialTheme.colorScheme.primary)
        }

        if (viewModel.reports.isNotEmpty()) {
            Text("Your Reports", style = MaterialTheme.typography.titleMedium)
            viewModel.reports.forEach { report ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(report.type, fontWeight = FontWeight.Bold)
                        Text("📍 ${report.location}", style = MaterialTheme.typography.bodySmall)
                        Text(report.description, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
    }
}
