// Passo 2: Atualize o arquivo `HabitViewModel.kt` no seu pacote principal.

package com.nullpointerqa.habitstracker // Altere para o seu nome de pacote

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nullpointerqa.habitstracker.HabitsRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.Date

/**
 * `ViewModel` para a tela de hábitos.
 * Ele gerencia o estado da UI e se comunica com o `HabitsRepository`.
 */
class HabitsViewModel(private val repository: HabitsRepository) : ViewModel() {

    // `StateFlow` que mantém a lista de hábitos e seus detalhes para a UI.
    val allHabits: StateFlow<List<HabitWithDetails>> =
        repository.allHabits.stateIn(
            scope = viewModelScope,
            // Inicia o `Flow` quando há pelo menos um coletor.
            started = SharingStarted.WhileSubscribed(5_000),
            // Define o valor inicial como uma lista vazia.
            initialValue = emptyList()
        )

    /**
     * Insere um novo hábito no banco de dados.
     */
    fun insertHabit(habit: Habit) {
        // Usa `viewModelScope.launch` para executar a operação em uma corrotina.
        viewModelScope.launch {
            repository.insertHabit(habit)
        }
    }

    /**
     * Atualiza um hábito existente.
     */
    fun updateHabit(habit: Habit) {
        viewModelScope.launch {
            repository.updateHabit(habit)
        }
    }

    /**
     * Deleta um hábito pelo seu ID.
     */
    fun deleteHabitById(habitId: Long) {
        viewModelScope.launch {
            repository.deleteHabitById(habitId)
        }
    }

    /**
     * Alterna o estado de conclusão diária de um hábito para a data atual.
     */
    fun toggleDailyCompletion(habitId: Long) {
        // Usa a data e a hora atuais.
        val currentDate = Date()
        viewModelScope.launch {
            repository.toggleDailyCompletion(habitId, currentDate)
        }
    }
}
