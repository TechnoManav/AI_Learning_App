package com.example.ailearningapp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.ailearningapp.data.Roadmap

@Composable
fun ProgressScreen(roadmap: Roadmap?) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Performance Analytics", style = MaterialTheme.typography.headlineMedium)

        if (roadmap == null) {
            Text("No roadmap generated yet.")
        } else {
            val totalTasks = roadmap.milestones.sumOf { it.tasks.size }
            val completedTasks = roadmap.milestones.sumOf { it.tasks.count { t -> t.isCompleted } }
            val progress = if (totalTasks > 0) completedTasks.toFloat() / totalTasks else 0f

            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Overall Progress", style = MaterialTheme.typography.titleMedium)
                    LinearProgressIndicator(
                        progress = { progress },
                        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
                    )
                    Text("${(progress * 100).toInt()}% of your goal completed")
                }
            }

            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Study Streak", style = MaterialTheme.typography.titleMedium)
                    Text("3 Days", style = MaterialTheme.typography.headlineLarge)
                    Text("Keep it up! You're in the top 10% of learners this week.", style = MaterialTheme.typography.bodySmall)
                }
            }
            
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("AI Insight", style = MaterialTheme.typography.titleMedium)
                    Text("You perform 20% better on quizzes in the morning. Consider scheduling your harder tasks before 10 AM.", style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
    }
}
