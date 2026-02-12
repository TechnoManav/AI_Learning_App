package com.example.ailearningapp.data

import java.time.LocalDate

data class UserPreferences(
    val goal: String = "",
    val knowledgeLevel: KnowledgeLevel = KnowledgeLevel.BEGINNER,
    val dailyMinutes: Int = 30,
    val preferredStyle: LearningStyle = LearningStyle.VIDEOS,
    val deadline: LocalDate? = null
)

enum class KnowledgeLevel {
    BEGINNER, INTERMEDIATE, ADVANCED
}

enum class LearningStyle {
    VIDEOS, NOTES, QUIZZES, PRACTICE
}

data class Roadmap(
    val id: String,
    val goal: String,
    val milestones: List<Milestone>,
    val estimatedCompletionDate: LocalDate
)

data class Milestone(
    val id: String,
    val title: String,
    val description: String,
    val tasks: List<StudyTask>,
    val isCompleted: Boolean = false
)

data class StudyTask(
    val id: String,
    val title: String,
    val durationMinutes: Int,
    val resourceUrl: String? = null,
    val type: LearningStyle,
    val isCompleted: Boolean = false
)
