// Passo 1: Crie um novo arquivo Kotlin chamado `Converters.kt` no seu pacote principal.

package com.nullpointerqa.habitstracker // Altere para o seu nome de pacote

import androidx.room.TypeConverter
import java.util.Date

/**
 * `TypeConverter` para o Room que lida com conversões de e para `java.util.Date`.
 * O Room não consegue lidar com objetos de data por padrão, então precisamos
 * convertê-los em um tipo que ele entenda (como um `Long`, que é um timestamp).
 */
class Converters {
    /**
     * Converte um `Long` (timestamp) para um objeto `Date`.
     * `@TypeConverter` indica ao Room que este método é um conversor de tipo.
     */
    @TypeConverter
    fun fromTimestamp(value: Long?): Date? {
        // Se o valor for nulo, retorna nulo. Caso contrário, cria uma nova Date.
        return value?.let { Date(it) }
    }

    /**
     * Converte um objeto `Date` para um `Long` (timestamp).
     * `@TypeConverter` indica ao Room que este método é um conversor de tipo.
     */
    @TypeConverter
    fun dateToTimestamp(date: Date?): Long? {
        // Se a data for nula, retorna nulo. Caso contrário, retorna o timestamp.
        return date?.time
    }
}
