// Passo 3: Atualize o arquivo `HabitDao.kt` no seu pacote principal.

package com.nullpointerqa.habitstracker // Altere para o seu nome de pacote

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import kotlinx.coroutines.flow.Flow
import java.util.Date

/**
 * `DAO` (Data Access Object) para a entidade `Habit`.
 * Define os métodos para interagir com o banco de dados.
 */
@Dao
interface HabitDao {

    /**
     * Insere um novo hábito no banco de dados.
     * `OnConflictStrategy.REPLACE` substitui o hábito se houver um conflito.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(habit: Habit)

    /**
     * Atualiza um hábito existente no banco de dados.
     */
    @Update
    suspend fun update(habit: Habit)

    /**
     * Deleta um hábito e suas conclusões diárias pelo ID.
     */
    @Query("DELETE FROM habits WHERE id = :habitId")
    suspend fun deleteHabit(habitId: Long)

    /**
     * Insere uma conclusão diária no banco de dados.
     * `OnConflictStrategy.REPLACE` substitui se houver um conflito.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDailyCompletion(dailyCompletion: DailyCompletion)

    /**
     * Deleta uma conclusão diária pelo ID do hábito e pela data.
     */
    @Query("DELETE FROM daily_completions WHERE habitId = :habitId AND completionDate = :completionDate")
    suspend fun deleteDailyCompletion(habitId: Long, completionDate: Date)

    /**
     * Retorna um `Flow` de todos os hábitos com seus detalhes.
     * `Transaction` garante que a operação de consulta seja atômica.
     */
    @Transaction
    @Query("SELECT * FROM habits")
    fun getAllHabitsWithDetails(): Flow<List<HabitWithDetails>>

    /**
     * Retorna um `Flow` de uma conclusão diária específica para um hábito em uma data.
     */
    @Query("SELECT * FROM daily_completions WHERE habitId = :habitId AND completionDate = :completionDate")
    fun getDailyCompletionForHabit(habitId: Long, completionDate: Date): Flow<DailyCompletion?>
}
