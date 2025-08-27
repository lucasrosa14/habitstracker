// Passo 4: Crie um novo arquivo Kotlin chamado `HabitDao.kt`

package com.nullpointerqa.habitstracker // Altere para o seu nome de pacote

import androidx.room.*
import kotlinx.coroutines.flow.Flow

/**
 * Interface de Acesso a Dados (DAO) para o Room.
 * Define os métodos que acessam o banco de dados.
 */
@Dao
interface HabitDao {

    // --- Operações com a tabela `habits` ---

    /**
     * Insere um novo hábito no banco de dados.
     * `onConflict = OnConflictStrategy.REPLACE` substitui o hábito se ele já existir.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(habit: Habit)

    /**
     * Atualiza um hábito existente.
     */
    @Update
    suspend fun update(habit: Habit)

    /**
     * Deleta um hábito.
     */
    @Delete
    suspend fun delete(habit: Habit)

    /**
     * Retorna todos os hábitos, observando as mudanças em tempo real.
     * @Query: Define uma consulta SQL para buscar todos os hábitos.
     */
    @Query("SELECT * FROM habits ORDER BY creationDate DESC")
    fun getAllHabits(): Flow<List<Habit>>

    /**
     * Retorna um único hábito pelo seu ID.
     */
    @Query("SELECT * FROM habits WHERE id = :id")
    fun getHabitById(id: Long): Flow<Habit>


    // --- Operações com a tabela `daily_completions` ---

    /**
     * Insere um registro de conclusão diária.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCompletion(completion: DailyCompletion)

    /**
     * Deleta um registro de conclusão diária.
     */
    @Delete
    suspend fun deleteCompletion(completion: DailyCompletion)


    // --- Operações de Relacionamento (`One-to-Many`) ---

    /**
     * Representa um hábito com sua lista de conclusões.
     * Esta classe de dados é usada para retornar o resultado da consulta de relação.
     */
    data class HabitWithCompletions(
        @Embedded val habit: Habit,
        @Relation(
            parentColumn = "id",
            entityColumn = "habitId"
        )
        val completions: List<DailyCompletion>
    )

    /**
     * Retorna um hábito e todos os seus registros de conclusão.
     */
    @Transaction
    @Query("SELECT * FROM habits WHERE id = :habitId")
    fun getHabitWithCompletions(habitId: Long): Flow<HabitWithCompletions>

    /**
     * Retorna todos os hábitos com suas respectivas conclusões.
     */
    @Transaction
    @Query("SELECT * FROM habits")
    fun getAllHabitsWithCompletions(): Flow<List<HabitWithCompletions>>
}
