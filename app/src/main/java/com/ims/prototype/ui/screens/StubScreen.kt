package com.ims.prototype.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun StubScreen(
    moduleKey: String,
    onBack: () -> Unit
) {
    val readableName = moduleKey
        .replace("_", " ")
        .split(" ")
        .joinToString(" ") { word ->
            val lower = word.lowercase()
            lower.replaceFirstChar { ch -> ch.uppercaseChar() }
        }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("$readableName", style = MaterialTheme.typography.headlineSmall)
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text("This module is intentionally stubbed.")
                Text("Reason: not selected in Task 3 implementation scope.")
            }
        }
        Button(onClick = onBack) { Text("Back to Dashboard") }
    }
}
