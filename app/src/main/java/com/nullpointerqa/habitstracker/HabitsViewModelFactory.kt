package com.nullpointerqa.habitstracker // Altere para o seu nome de pacote

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nullpointerqa.habitstracker.HabitsRepository
import com.nullpointerqa.habitstracker.HabitsViewModel

/**
 * `ViewModelFactory` personalizado para criar uma instância de `HabitsViewModel`.
 * Isso permite passar o `HabitsRepository` como um parâmetro para o construtor do ViewModel.
 */
class HabitsViewModelFactory(private val repository: HabitsRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        // Verifica se a classe do modelo é um `HabitsViewModel`.
        if (modelClass.isAssignableFrom(HabitsViewModel::class.java)) {
            // Se for, cria uma nova instância de `HabitsViewModel` com o repositório.
            @Suppress("UNCHECKED_CAST")
            return HabitsViewModel(repository) as T
        }
        // Se não for, lança uma exceção.
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
