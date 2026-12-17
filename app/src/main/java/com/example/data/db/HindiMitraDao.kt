package com.example.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface HindiMitraDao {

    // --- Lessons ---
    @Query("SELECT * FROM lessons WHERE isPublished = 1 ORDER BY levelNumber ASC, chapterOrder ASC, id ASC")
    fun observePublishedLessons(): Flow<List<LessonEntity>>

    @Query("SELECT * FROM lessons ORDER BY levelNumber ASC, chapterOrder ASC, id ASC")
    fun observeAllLessons(): Flow<List<LessonEntity>>

    @Query("SELECT * FROM lessons WHERE id = :lessonId LIMIT 1")
    fun observeLessonById(lessonId: Long): Flow<LessonEntity?>

    @Query("SELECT * FROM lessons WHERE id = :lessonId LIMIT 1")
    suspend fun getLessonById(lessonId: Long): LessonEntity?

    @Query("SELECT COUNT(*) FROM lessons")
    suspend fun getLessonCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLesson(lesson: LessonEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLessons(lessons: List<LessonEntity>): List<Long>

    @Update
    suspend fun updateLesson(lesson: LessonEntity)

    @Query("DELETE FROM lessons WHERE id = :lessonId")
    suspend fun deleteLessonById(lessonId: Long)

    @Query("UPDATE lessons SET isCompleted = :completed, lastStudiedAt = :timestamp WHERE id = :lessonId")
    suspend fun markLessonCompleted(lessonId: Long, completed: Boolean, timestamp: Long)

    @Query("UPDATE lessons SET lastStudiedAt = :timestamp WHERE id = :lessonId")
    suspend fun markLessonStudied(lessonId: Long, timestamp: Long)

    @Query("UPDATE lessons SET isCompleted = 0, lastStudiedAt = 0")
    suspend fun resetLessonProgress()

    // --- Vocabulary ---
    @Query("SELECT * FROM vocab_items ORDER BY levelNumber ASC, id ASC")
    fun observeAllVocab(): Flow<List<VocabItemEntity>>

    @Query("SELECT * FROM vocab_items WHERE lessonId = :lessonId ORDER BY id ASC")
    fun observeVocabByLesson(lessonId: Long): Flow<List<VocabItemEntity>>

    @Query("SELECT * FROM vocab_items WHERE isFavorite = 1 ORDER BY id DESC")
    fun observeFavoriteVocab(): Flow<List<VocabItemEntity>>

    @Query(
        """
        SELECT * FROM vocab_items
        WHERE hindi LIKE '%' || :query || '%'
           OR transliteration LIKE '%' || :query || '%'
           OR tamil LIKE '%' || :query || '%'
           OR english LIKE '%' || :query || '%'
           OR category LIKE '%' || :query || '%'
        ORDER BY levelNumber ASC, id ASC
        """
    )
    fun searchVocab(query: String): Flow<List<VocabItemEntity>>

    @Query("SELECT * FROM vocab_items")
    suspend fun getAllVocabOnce(): List<VocabItemEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVocab(item: VocabItemEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVocabList(items: List<VocabItemEntity>)

    @Update
    suspend fun updateVocab(item: VocabItemEntity)

    @Query("DELETE FROM vocab_items WHERE id = :id")
    suspend fun deleteVocabById(id: Long)

    @Query("DELETE FROM vocab_items WHERE lessonId = :lessonId")
    suspend fun deleteVocabByLesson(lessonId: Long)

    @Query("UPDATE vocab_items SET isFavorite = :favorite WHERE id = :id")
    suspend fun setVocabFavorite(id: Long, favorite: Boolean)

    @Query("UPDATE vocab_items SET isLearned = :learned WHERE id = :id")
    suspend fun setVocabLearned(id: Long, learned: Boolean)

    @Query("UPDATE vocab_items SET isLearned = 0")
    suspend fun resetVocabLearned()

    // --- Quizzes ---
    @Query("SELECT * FROM quiz_questions ORDER BY levelNumber ASC, id ASC")
    fun observeAllQuizzes(): Flow<List<QuizQuestionEntity>>

    @Query("SELECT * FROM quiz_questions WHERE lessonId = :lessonId ORDER BY id ASC")
    fun observeQuizzesByLesson(lessonId: Long): Flow<List<QuizQuestionEntity>>

    @Query("SELECT * FROM quiz_questions")
    suspend fun getAllQuizzesOnce(): List<QuizQuestionEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuiz(quiz: QuizQuestionEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuizzes(quizzes: List<QuizQuestionEntity>)

    @Update
    suspend fun updateQuiz(quiz: QuizQuestionEntity)

    @Query("DELETE FROM quiz_questions WHERE id = :id")
    suspend fun deleteQuizById(id: Long)

    // --- Conversations ---
    @Query("SELECT * FROM conversations ORDER BY levelNumber ASC, id ASC")
    fun observeAllConversations(): Flow<List<ConversationEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertConversations(items: List<ConversationEntity>)

    @Query("UPDATE conversations SET isPracticed = 1 WHERE id = :id")
    suspend fun markConversationPracticed(id: Long)

    @Query("UPDATE conversations SET isPracticed = 0")
    suspend fun resetConversations()

    // --- Stories ---
    @Query("SELECT * FROM stories ORDER BY levelNumber ASC, id ASC")
    fun observeAllStories(): Flow<List<StoryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertStories(items: List<StoryEntity>)

    @Query("UPDATE stories SET isRead = 1 WHERE id = :id")
    suspend fun markStoryRead(id: Long)

    @Query("UPDATE stories SET isRead = 0")
    suspend fun resetStories()

    // --- Progress ---
    @Query("SELECT * FROM user_progress WHERE id = 1 LIMIT 1")
    fun observeUserProgress(): Flow<UserProgressEntity?>

    @Query("SELECT * FROM user_progress WHERE id = 1 LIMIT 1")
    suspend fun getUserProgressOnce(): UserProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertUserProgress(progress: UserProgressEntity)

    // --- Achievements ---
    @Query("SELECT * FROM achievements ORDER BY isUnlocked DESC, targetCount ASC")
    fun observeAchievements(): Flow<List<AchievementEntity>>

    @Query("SELECT * FROM achievements")
    suspend fun getAchievementsOnce(): List<AchievementEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAchievements(items: List<AchievementEntity>)
}
