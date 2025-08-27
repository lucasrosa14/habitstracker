// Passo 4: Crie um novo arquivo Kotlin chamado `HabitViewModel.kt` no seu pacote principal.

package com.nullpointerqa.habitstracker // Altere para o seu nome de pacote

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

/**
 * ViewModel que gerencia a lógica da UI e os dados.
 * Ele sobrevive às mudanças de configuração da tela.
 */
class HabitViewModel(private val repository: HabitsRepository) : ViewModel() {

    // A propriedade que contém todos os hábitos agora é um Flow, não um StateFlow.
    val allHabits: Flow<List<HabitWithDetails>> = repository.allHabits

    /**
     * Insere um novo hábito no banco de dados.
     * Usamos viewModelScope para garantir que a coroutine seja cancelada quando o ViewModel for limpo.
     */
    fun insertHabit(habit: Habit) = viewModelScope.launch {
        repository.insertHabit(habit)
    }

    /**
     * Deleta um hábito do banco de dados.
     */
    fun deleteHabit(habitId: Long) = viewModelScope.launch {
        repository.deleteHabit(habitId)
    }
}

/**
 * A Factory é necessária para instanciar o ViewModel com o repositório como argumento.
 */
class HabitsViewModelFactory(private val repository: HabitsRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(HabitViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return HabitViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
