package com.nullpointerqa.habitstracker // Altere para o seu nome de pacote

import androidx.room.TypeConverter
import java.util.Date

/**
 * Classe que contém métodos de conversão de tipos para o Room.
 * O Room não sabe como armazenar diretamente a classe `java.util.Date`, então precisamos
 * fornecer um conversor que a transforme em um tipo que ele entenda, como Long.
 */
class Converters {

    /**
     * Converte um timestamp (Long) para um objeto Date.
     */
    @TypeConverter
    fun fromTimestamp(value: Long?): Date? {
        return value?.let { Date(it) }
    }

    /**
     * Converte um objeto Date para um timestamp (Long).
     */
    @TypeConverter
    fun dateToTimestamp(date: Date?): Long? {
        return date?.time
    }
}
