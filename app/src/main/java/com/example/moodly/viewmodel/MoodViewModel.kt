package com.example.moodly.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.moodly.data.Mood
import com.example.moodly.data.MoodDatabase
import com.example.moodly.data.MoodRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

// AndroidViewModel permite usar el contexto de la aplicación, esencial para Room
class MoodViewModel(application: Application) : AndroidViewModel(application) {

    // El Repositorio es una dependencia de MoodViewModel
    private val repository: MoodRepository

    // LiveData que expone la lista de estados de ánimo a la UI
    val allMoods: LiveData<List<Mood>>

    init {
        // 1. Obtiene la instancia Singleton de la base de datos (BD)
        val dao = MoodDatabase.getDatabase(application).moodDao()

        // 2. Crea una instancia del Repositorio, pasándole el DAO
        repository = MoodRepository(dao)

        // 3. Asigna el LiveData del Repositorio a la propiedad pública
        allMoods = repository.allMoods
    }

    /**
     * Inserta un nuevo registro de estado de ánimo.
     * La operación de base de datos se ejecuta en un hilo de fondo (IO)
     * para evitar bloquear la interfaz de usuario.
     */
    fun insert(mood: Mood) = viewModelScope.launch(Dispatchers.IO) {
        repository.insert(mood)
    }

    // (Opcional: Agregar función de ejemplo para eliminar un registro)
    fun delete(mood: Mood) = viewModelScope.launch(Dispatchers.IO) {
        repository.delete(mood)
    }
}
