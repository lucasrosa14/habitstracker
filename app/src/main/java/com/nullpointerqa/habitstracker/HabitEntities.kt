// Passo 1: Atualize o arquivo `HabitEntities.kt` no seu pacote principal.

package com.nullpointerqa.habitstracker // Altere para o seu nome de pacote

import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import androidx.room.Relation
import java.util.Date

/**
 * Representa a tabela `habits` no banco de dados Room.
 * `@PrimaryKey(autoGenerate = true)`: Define `id` como chave primária com auto-incremento.
 */
@Entity(tableName = "habits")
data class Habit(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val description: String
)

/**
 * Representa a tabela `daily_completions` no banco de dados Room.
 * `@Entity(foreignKeys = [...])`: Define a chave estrangeira para a tabela `habits`.
 * `@Index(value = ["habitId"])`: Cria um índice para a coluna `habitId` para melhorar o desempenho.
 */
@Entity(
    tableName = "daily_completions",
    foreignKeys = [
        ForeignKey(
            entity = Habit::class,
            parentColumns = ["id"],
            childColumns = ["habitId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["habitId"])]
)
data class DailyCompletion(
    @PrimaryKey(autoGenerate = true)
    val completionId: Long = 0,
    val habitId: Long,
    val completionDate: Date // O `TypeConverter` lida com este tipo.
)

/**
 * Classe de dados para combinar um `Habit` com suas `DailyCompletion`s.
 * Isso permite que o Room retorne os dados combinados em uma única query.
 */
data class HabitWithDetails(
    // `@Embedded` incorpora as propriedades da classe `Habit` diretamente.
    @Embedded val habit: Habit,
    // `@Relation` define a relação entre `Habit` e `DailyCompletion`.
    @Relation(
        parentColumn = "id", // A coluna na tabela pai (`habits`)
        entityColumn = "habitId" // A coluna na tabela filha (`daily_completions`)
    )
    val dailyCompletions: List<DailyCompletion>
)
