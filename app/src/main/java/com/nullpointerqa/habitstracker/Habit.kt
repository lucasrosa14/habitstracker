package com.nullpointerqa.habitstracker

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Representa um único hábito na nossa tabela do banco de dados.
 * @Entity: Define esta classe como uma tabela no Room.
 * @PrimaryKey: Define o ID como chave primária, que será gerada automaticamente.
 */
@Entity(tableName = "habits")
data class Habit(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val description: String,
    val creationDate: Long = System.currentTimeMillis()
)