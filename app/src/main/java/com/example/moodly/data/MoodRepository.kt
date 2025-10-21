package com.example.moodly.data

import androidx.lifecycle.LiveData

class MoodRepository(private val dao: MoodDao) {
    // 1. LiveData con todos los registros, que se actualizará automáticamente.
    val allMoods: LiveData<List<Mood>> = dao.getAllMoods()

    // 2. Método para insertar un registro (se ejecuta en un coroutine).
    suspend fun insert(mood: Mood) = dao.insertMood(mood)

    // 3. Método para eliminar un registro (se ejecuta en un coroutine).
    suspend fun delete(mood: Mood) = dao.deleteMood(mood)
}