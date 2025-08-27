// Passo 7: Crie um novo arquivo Kotlin chamado `HabitsRepository.kt` no seu pacote principal.

package com.nullpointerqa.habitstracker // Altere para o seu nome de pacote

import androidx.annotation.WorkerThread
import kotlinx.coroutines.flow.Flow
import java.util.Date
import com.nullpointerqa.habitstracker.Habit // Importa a classe Habit
import com.nullpointerqa.habitstracker.HabitDao // Importa a interface HabitDao
import com.nullpointerqa.habitstracker.DailyCompletion // Importa a classe DailyCompletion
import com.nullpointerqa.habitstracker.HabitDao.HabitWithCompletions // Importa a classe auxiliar para a relação

/**
 * Repositório que fornece uma API de acesso a dados limpa para o resto do aplicativo.
 * A anotação @WorkerThread indica que as operações podem ser realizadas em uma thread de worker.
 */
class HabitsRepository(private val habitDao: HabitDao) {

    /**
     * Retorna todos os hábitos do banco de dados como um Flow.
     * O Flow permite que o ViewModel observe as mudanças em tempo real.
     */
    val allHabits: Flow<List<Habit>> = habitDao.getAllHabits()

    /**
     * Retorna um único hábito pelo seu ID.
     */
    fun getHabitById(id: Long): Flow<Habit> {
        return habitDao.getHabitById(id)
    }

    /**
     * Insere um novo hábito no banco de dados.
     */
    @Suppress("RedundantSuspendModifier")
    @WorkerThread
    suspend fun insertHabit(habit: Habit) {
        habitDao.insert(habit)
    }

    /**
     * Atualiza um hábito existente.
     */
    @Suppress("RedundantSuspendModifier")
    @WorkerThread
    suspend fun updateHabit(habit: Habit) {
        habitDao.update(habit)
    }

    /**
     * Deleta um hábito e seus registros de conclusão.
     */
    @Suppress("RedundantSuspendModifier")
    @WorkerThread
    suspend fun deleteHabit(habit: Habit) {
        habitDao.delete(habit)
    }

    /**
     * Insere um registro de conclusão diária.
     */
    @Suppress("RedundantSuspendModifier")
    @WorkerThread
    suspend fun insertCompletion(habitId: Long, date: Date) {
        val completion = DailyCompletion(habitId = habitId, date = date.time)
        habitDao.insertCompletion(completion)
    }

    /**
     * Retorna um hábito e todos os seus registros de conclusão.
     */
    fun getHabitWithCompletions(habitId: Long): Flow<HabitWithCompletions> {
        return habitDao.getHabitWithCompletions(habitId)
    }

    /**
     * Deleta um registro de conclusão diária.
     */
    @Suppress("RedundantSuspendModifier")
    @WorkerThread
    suspend fun deleteCompletion(habitId: Long, date: Date) {
        val completion = DailyCompletion(habitId = habitId, date = date.time)
        habitDao.deleteCompletion(completion)
    }
}
