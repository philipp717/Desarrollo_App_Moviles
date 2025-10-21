package com.example.moodly.data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Entidad que representa una entrada del diario de estado de ánimo.
 *
 * - id: clave primaria autogenerada.
 * - moodText: texto con la descripción breve del estado de ánimo.
 * - date: fecha de la entrada en formato dd/MM/yyyy (String por simplicidad).
 * - audioPath: ruta local al archivo de audio (nullable).
 */
@Entity(tableName = "moods")
data class Mood(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    val id: Int = 0,

    @ColumnInfo(name = "mood_text")
    val moodText: String,

    @ColumnInfo(name = "date")
    val date: String,

    @ColumnInfo(name = "audio_path")
    val audioPath: String? = null
)
