package com.example.moodly.data

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query

@Dao
interface MoodDao {

    // Devuelve todos los registros, ordenados por id descendente (más recientes primero)
    @Query("SELECT * FROM moods ORDER BY id DESC")
    fun getAllMoods(): LiveData<List<Mood>>

    // Inserta una entrada; Room generará el código necesario
    @Insert
    suspend fun insertMood(mood: Mood)

    // Elimina una entrada
    @Delete
    suspend fun deleteMood(mood: Mood)
}
