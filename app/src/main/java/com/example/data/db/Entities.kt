package com.example.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "lessons")
data class LessonEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val levelNumber: Int,
    val chapterOrder: Int,
    val category: String,
    val titleHindi: String,
    val titleTranslit: String,
    val titleTamil: String,
    val titleEnglish: String,
    val descriptionTamil: String,
    val descriptionEnglish: String,
    val grammarNoteTamil: String,
    val grammarNoteEnglish: String,
    val isCompleted: Boolean = false,
    val isTeacherCreated: Boolean = false,
    val isPublished: Boolean = true,
    val lastStudiedAt: Long = 0L,
    val audioUri: String = ""
)

@Entity(tableName = "vocab_items")
data class VocabItemEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val lessonId: Long,
    val levelNumber: Int,
    val category: String,
    val hindi: String,
    val transliteration: String,
    val tamil: String,
    val english: String,
    val exampleHindi: String,
    val exampleTranslit: String,
    val exampleTamil: String,
    val exampleEnglish: String,
    val wordBreakdown: String = "",
    val grammarTipTamil: String = "",
    val grammarTipEnglish: String = "",
    val isFavorite: Boolean = false,
    val isLearned: Boolean = false,
    val isTeacherCreated: Boolean = false,
    val audioUri: String = ""
)

@Entity(tableName = "quiz_questions")
data class QuizQuestionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val lessonId: Long,
    val levelNumber: Int,
    val questionType: String, // MCQ, FILL_BLANK, SENTENCE_ARRANGE, GRAMMAR, TRANSLATION, READING_COMP, LISTEN_IDENTIFY
    val promptHindi: String,
    val promptTranslit: String,
    val promptTamil: String,
    val promptEnglish: String,
    val optionsPipe: String, // Pipe-separated options "opt1|opt2|opt3|opt4"
    val correctAnswer: String,
    val explanationTamil: String,
    val explanationEnglish: String,
    val isTeacherCreated: Boolean = false
)

@Entity(tableName = "conversations")
data class ConversationEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val category: String,
    val titleHindi: String,
    val titleTranslit: String,
    val titleTamil: String,
    val titleEnglish: String,
    val speakerA: String,
    val speakerB: String,
    val levelNumber: Int,
    val linesJson: String,
    val isPracticed: Boolean = false
)

@Entity(tableName = "stories")
data class StoryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val category: String,
    val titleHindi: String,
    val titleTranslit: String,
    val titleTamil: String,
    val titleEnglish: String,
    val levelNumber: Int,
    val sentencesJson: String,
    val glossaryJson: String,
    val moralTamil: String,
    val moralEnglish: String,
    val isRead: Boolean = false
)

@Entity(tableName = "user_progress")
data class UserProgressEntity(
    @PrimaryKey val id: Int = 1,
    val streakDays: Int = 1,
    val lastActiveDate: String = "",
    val totalMinutesSpent: Int = 0,
    val totalQuizAttempts: Int = 0,
    val totalQuizCorrect: Int = 0,
    val dailyChallengeCompletedDate: String = "",
    val weakTopicsPipe: String = ""
)

@Entity(tableName = "achievements")
data class AchievementEntity(
    @PrimaryKey val id: String,
    val titleEnglish: String,
    val titleTamil: String,
    val descriptionEnglish: String,
    val descriptionTamil: String,
    val iconKey: String,
    val isUnlocked: Boolean = false,
    val unlockedAt: Long = 0L,
    val targetCount: Int = 1,
    val currentCount: Int = 0
)
