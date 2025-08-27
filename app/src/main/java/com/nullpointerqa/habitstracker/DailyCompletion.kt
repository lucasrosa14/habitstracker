package com.nullpointerqa.habitstracker // Altere para o seu nome de pacote

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Representa o registro de conclusão de um hábito em um dia específico.
 * @Entity: Define esta classe como uma tabela no Room.
 * @PrimaryKey: Usamos uma chave primária composta pelo ID do hábito e a data.
 * @ForeignKey: Define a chave estrangeira para se conectar com a tabela `Habit`.
 * @Index: Opcional, mas recomendado para otimizar o desempenho de buscas.
 */
@Entity(
    tableName = "daily_completions",
    primaryKeys = ["habitId", "date"],
    foreignKeys = [ForeignKey(
        entity = Habit::class,
        parentColumns = ["id"],
        childColumns = ["habitId"],
        onDelete = ForeignKey.CASCADE
    )],
    indices = [Index(value = ["habitId"])]
)
data class DailyCompletion(
    val habitId: Long,
    val date: Long // Armazenaremos a data como um timestamp (Long)
)
