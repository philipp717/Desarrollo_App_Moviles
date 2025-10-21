package com.example.moodly.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

// Version inicial 1. Si agregas campos después deberás incrementar la versión y crear migraciones.
@Database(entities = [Mood::class], version = 1, exportSchema = true)
abstract class MoodDatabase : RoomDatabase() {

    abstract fun moodDao(): MoodDao

    companion object {
        // Volatile para que todos threads vean la última instancia
        @Volatile
        private var INSTANCE: MoodDatabase? = null

        fun getDatabase(context: Context): MoodDatabase {
            // Double-check locking singleton
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    MoodDatabase::class.java,
                    "mood_db"
                )
                    // puedes agregar .fallbackToDestructiveMigration() solo en desarrollo
                    // .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
