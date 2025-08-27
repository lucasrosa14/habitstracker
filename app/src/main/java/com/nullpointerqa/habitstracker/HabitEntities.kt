// Passo 1: Crie um novo arquivo Kotlin chamado `HabitEntities.kt` no seu pacote principal.

package com.nullpointerqa.habitstracker // Altere para o seu nome de pacote

import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import java.util.Date

/**
 * A anotação @TypeConverters aqui é a correção para o erro de build.
 * Isso informa ao Room que ele precisa usar a classe Converters para lidar
 * com tipos de dados que ele não consegue armazenar por padrão, como a classe Date.
 */
@Entity(tableName = "habits")
@TypeConverters(Converters::class)
data class Habit(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val description: String,
    val creationDate: Date, // A propriedade Date que precisava de um conversor.
    var isDone: Boolean = false // Um campo para rastrear se o hábito foi concluído hoje.
)

/**
 * Entidade para rastrear as conclusões diárias de um hábito.
 * A anotação @TypeConverters também é necessária aqui para a propriedade Date.
 * A anotação @Entity com primaryKeys compostas cria uma chave primária
 * que é uma combinação de habitId e date.
 */
@Entity(tableName = "daily_completions",
    primaryKeys = ["habitId", "date"]
)
@TypeConverters(Converters::class)
data class DailyCompletion(
    val habitId: Long,
    val date: Date // A outra propriedade Date que precisava de um conversor.
)

/**
 * Uma classe de dados que representa um hábito com suas estatísticas.
 * Room pode retornar um objeto dessa classe combinando dados de múltiplas tabelas.
 * A anotação @Embedded é usada para que Room entenda que o 'habit' é um objeto
 * que deve ser inserido na tabela pai.
 */
data class HabitWithDetails(
    @Embedded
    val habit: Habit,
    val totalCompletions: Int,
    val streak: Int
)
