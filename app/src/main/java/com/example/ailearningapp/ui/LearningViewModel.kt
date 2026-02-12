package com.example.ailearningapp.ui

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.ailearningapp.data.KnowledgeLevel
import com.example.ailearningapp.data.LearningStyle
import com.example.ailearningapp.data.Milestone
import com.example.ailearningapp.data.Roadmap
import com.example.ailearningapp.data.StudyTask
import com.example.ailearningapp.data.UserPreferences
import java.time.LocalDate
import java.util.UUID

class LearningViewModel : ViewModel() {

    private val _userPreferences = mutableStateOf(UserPreferences())
    val userPreferences: State<UserPreferences> = _userPreferences

    private val _roadmap = mutableStateOf<Roadmap?>(null)
    val roadmap: State<Roadmap?> = _roadmap

    fun updatePreferences(prefs: UserPreferences) {
        _userPreferences.value = prefs
    }

    fun generateRoadmap() {
        // Mock AI logic to generate a roadmap based on preferences
        val prefs = _userPreferences.value
        val milestones = listOf(
            Milestone(
                id = UUID.randomUUID().toString(),
                title = "Foundations of ${prefs.goal}",
                description = "Basic concepts and introductory materials.",
                tasks = listOf(
                    StudyTask(UUID.randomUUID().toString(), "Intro Video", 20, type = LearningStyle.VIDEOS),
                    StudyTask(UUID.randomUUID().toString(), "Concept Quiz", 10, type = LearningStyle.QUIZZES)
                )
            ),
            Milestone(
                id = UUID.randomUUID().toString(),
                title = "Intermediate ${prefs.goal}",
                description = "Applying concepts in practice.",
                tasks = listOf(
                    StudyTask(UUID.randomUUID().toString(), "Deep Dive Notes", 30, type = LearningStyle.NOTES),
                    StudyTask(UUID.randomUUID().toString(), "Practice Problems", 45, type = LearningStyle.PRACTICE)
                )
            )
        )

        _roadmap.value = Roadmap(
            id = UUID.randomUUID().toString(),
            goal = prefs.goal,
            milestones = milestones,
            estimatedCompletionDate = prefs.deadline ?: LocalDate.now().plusMonths(3)
        )
    }

    fun toggleTaskCompletion(milestoneId: String, taskId: String) {
        _roadmap.value = _roadmap.value?.let { currentRoadmap ->
            currentRoadmap.copy(
                milestones = currentRoadmap.milestones.map { milestone ->
                    if (milestone.id == milestoneId) {
                        milestone.copy(
                            tasks = milestone.tasks.map { task ->
                                if (task.id == taskId) {
                                    task.copy(isCompleted = !task.isCompleted)
                                } else task
                            },
                            isCompleted = milestone.tasks.all { it.isCompleted } // Simple logic: if all tasks done
                        )
                    } else milestone
                }
            )
        }
    }
}
