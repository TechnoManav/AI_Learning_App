package com.example.ailearningapp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.ailearningapp.data.KnowledgeLevel
import com.example.ailearningapp.data.LearningStyle
import com.example.ailearningapp.data.UserPreferences

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OnboardingScreen(
    onComplete: (UserPreferences) -> Unit
) {
    var goal by remember { mutableStateOf("") }
    var dailyMinutes by remember { mutableStateOf("30") }
    var selectedLevel by remember { mutableStateOf(KnowledgeLevel.BEGINNER) }
    var selectedStyle by remember { mutableStateOf(LearningStyle.VIDEOS) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Personalize Your Learning", style = MaterialTheme.typography.headlineMedium)

        OutlinedTextField(
            value = goal,
            onValueChange = { goal = it },
            label = { Text("What do you want to learn?") },
            modifier = Modifier.fillMaxWidth()
        )

        Text("Knowledge Level")
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            KnowledgeLevel.values().forEach { level ->
                FilterChip(
                    selected = selectedLevel == level,
                    onClick = { selectedLevel = level },
                    label = { Text(level.name) }
                )
            }
        }

        OutlinedTextField(
            value = dailyMinutes,
            onValueChange = { dailyMinutes = it },
            label = { Text("Daily study time (minutes)") },
            modifier = Modifier.fillMaxWidth()
        )

        Text("Preferred Learning Style")
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            LearningStyle.values().forEach { style ->
                FilterChip(
                    selected = selectedStyle == style,
                    onClick = { selectedStyle = style },
                    label = { Text(style.name) }
                )
            }
        }

        Button(
            onClick = {
                onComplete(
                    UserPreferences(
                        goal = goal,
                        knowledgeLevel = selectedLevel,
                        dailyMinutes = dailyMinutes.toIntOrNull() ?: 30,
                        preferredStyle = selectedStyle
                    )
                )
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = goal.isNotBlank()
        ) {
            Text("Generate My Roadmap")
        }
    }
}
