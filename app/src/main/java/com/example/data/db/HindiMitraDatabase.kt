package com.example.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        LessonEntity::class,
        VocabItemEntity::class,
        QuizQuestionEntity::class,
        ConversationEntity::class,
        StoryEntity::class,
        UserProgressEntity::class,
        AchievementEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class HindiMitraDatabase : RoomDatabase() {
    abstract fun hindiMitraDao(): HindiMitraDao

    companion object {
        @Volatile
        private var INSTANCE: HindiMitraDatabase? = null

        fun getInstance(context: Context): HindiMitraDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    HindiMitraDatabase::class.java,
                    "hindi_mitra_db"
                ).fallbackToDestructiveMigration(dropAllTables = true)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
