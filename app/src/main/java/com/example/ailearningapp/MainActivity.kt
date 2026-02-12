package com.example.ailearningapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.ailearningapp.ui.*
import com.example.ailearningapp.ui.theme.AILearningAppTheme

class MainActivity : ComponentActivity() {
    private val viewModel: LearningViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AILearningAppTheme {
                val roadmap by viewModel.roadmap
                var selectedTab by remember { mutableIntStateOf(0) }

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    bottomBar = {
                        if (roadmap != null) {
                            NavigationBar {
                                NavigationBarItem(
                                    selected = selectedTab == 0,
                                    onClick = { selectedTab = 0 },
                                    icon = { Icon(Icons.Filled.Check, contentDescription = "Dashboard") },
                                    label = { Text("Plan") }
                                )
                                NavigationBarItem(
                                    selected = selectedTab == 1,
                                    onClick = { selectedTab = 1 },
                                    icon = { Icon(Icons.Filled.Star, contentDescription = "AI Tutor") },
                                    label = { Text("Tutor") }
                                )
                                NavigationBarItem(
                                    selected = selectedTab == 2,
                                    onClick = { selectedTab = 2 },
                                    icon = { Icon(Icons.Filled.Build, contentDescription = "Focus") },
                                    label = { Text("Focus") }
                                )
                                NavigationBarItem(
                                    selected = selectedTab == 3,
                                    onClick = { selectedTab = 3 },
                                    icon = { Icon(Icons.Filled.Info, contentDescription = "Progress") },
                                    label = { Text("Stats") }
                                )
                            }
                        }
                    }
                ) { innerPadding ->
                    Surface(modifier = Modifier.padding(innerPadding)) {
                        if (roadmap == null) {
                            OnboardingScreen(
                                onComplete = { prefs ->
                                    viewModel.updatePreferences(prefs)
                                    viewModel.generateRoadmap()
                                }
                            )
                        } else {
                            when (selectedTab) {
                                0 -> DashboardScreen(
                                    roadmap = roadmap!!,
                                    onTaskToggle = { milestoneId, taskId ->
                                        viewModel.toggleTaskCompletion(milestoneId, taskId)
                                    }
                                )
                                1 -> ChatScreen()
                                2 -> FocusTimerScreen()
                                3 -> ProgressScreen(roadmap = roadmap)
                            }
                        }
                    }
                }
            }
        }
    }
}
