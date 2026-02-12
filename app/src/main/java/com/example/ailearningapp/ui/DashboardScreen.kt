package com.example.ailearningapp.ui

import android.content.Intent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import com.example.ailearningapp.data.Milestone
import com.example.ailearningapp.data.Roadmap
import com.example.ailearningapp.data.StudyTask

@Composable
fun DashboardScreen(
    roadmap: Roadmap,
    onTaskToggle: (String, String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Your Path to ${roadmap.goal}",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        Text(
            text = "Estimated Completion: ${roadmap.estimatedCompletionDate}",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.secondary
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(roadmap.milestones) { milestone ->
                MilestoneItem(milestone, onTaskToggle)
            }
        }
    }
}

@Composable
fun MilestoneItem(
    milestone: Milestone,
    onTaskToggle: (String, String) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = if (milestone.isCompleted) MaterialTheme.colorScheme.surfaceVariant else MaterialTheme.colorScheme.surface
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = milestone.title,
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.weight(1f)
                )
                if (milestone.isCompleted) {
                    Icon(Icons.Filled.CheckCircle, contentDescription = "Completed", tint = MaterialTheme.colorScheme.primary)
                }
            }
            Text(text = milestone.description, style = MaterialTheme.typography.bodyMedium)
            
            Spacer(modifier = Modifier.height(8.dp))
            
            milestone.tasks.forEach { task ->
                TaskItem(milestone.id, task, onTaskToggle)
            }
        }
    }
}

@Composable
fun TaskItem(
    milestoneId: String,
    task: StudyTask,
    onTaskToggle: (String, String) -> Unit
) {
    val context = LocalContext.current
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = { onTaskToggle(milestoneId, task.id) }) {
            Icon(
                imageVector = if (task.isCompleted) Icons.Filled.CheckCircle else Icons.Filled.PlayArrow,
                contentDescription = null,
                tint = if (task.isCompleted) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
            )
        }
        Column(modifier = Modifier.weight(1f)) {
            Text(text = task.title, style = MaterialTheme.typography.bodyLarge)
            Text(text = "${task.durationMinutes} min • ${task.type.name}", style = MaterialTheme.typography.bodySmall)
        }
        if (task.resourceUrl != null) {
            IconButton(onClick = {
                val intent = Intent(Intent.ACTION_VIEW, task.resourceUrl.toUri())
                context.startActivity(intent)
            }) {
                Icon(Icons.Filled.Info, contentDescription = "Open Resource")
            }
        }
    }
}
