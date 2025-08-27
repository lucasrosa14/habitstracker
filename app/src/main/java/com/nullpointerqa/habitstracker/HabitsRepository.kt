// Passo 3: Atualize o arquivo `HabitsRepository.kt` no seu pacote principal.

package com.nullpointerqa.habitstracker // Altere para o seu nome de pacote

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import java.util.Date

/**
 * `Repository` que atua como uma fonte única de dados.
 * Ele fornece uma API limpa para a UI e lida com a lógica de dados.
 */
class HabitsRepository(private val habitDao: HabitDao) {

    // Expõe um `Flow` de `HabitWithDetails` da base de dados.
    val allHabits: Flow<List<HabitWithDetails>> = habitDao.getAllHabitsWithDetails()

    /**
     * Insere um novo hábito.
     */
    suspend fun insertHabit(habit: Habit) {
        habitDao.insert(habit)
    }

    /**
     * Atualiza um hábito existente.
     */
    suspend fun updateHabit(habit: Habit) {
        habitDao.update(habit)
    }

    /**
     * Deleta um hábito pelo seu ID.
     */
    suspend fun deleteHabitById(habitId: Long) {
        habitDao.deleteHabit(habitId)
    }

    /**
     * Alterna o estado de conclusão diária para um hábito.
     */
    suspend fun toggleDailyCompletion(habitId: Long, completionDate: Date) {
        // Verifica se o hábito já foi concluído na data fornecida.
        val existingCompletion = habitDao.getDailyCompletionForHabit(habitId, completionDate).
            // Acessa o valor do `Flow` (o DailyCompletion ou null).
            // Note: `first()` é uma operação de terminal, ela coleta o primeiro valor e cancela.
            // Para UI, `Flow`s são melhores. No repositório, `first()` é aceitável.
        first()

        if (existingCompletion == null) {
            // Se não houver conclusão, insere uma nova.
            val newCompletion = DailyCompletion(
                habitId = habitId,
                completionDate = completionDate
            )
            habitDao.insertDailyCompletion(newCompletion)
        } else {
            // Se houver uma conclusão, a deleta.
            habitDao.deleteDailyCompletion(habitId, completionDate)
        }
    }
}
