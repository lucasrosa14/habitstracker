// Este arquivo contém a tela principal do aplicativo.

package com.nullpointerqa.habitstracker // Altere para o seu nome de pacote

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.Date
import java.util.concurrent.TimeUnit
import kotlin.math.absoluteValue

/**
 * Tela principal que exibe a lista de hábitos e permite adicionar novos.
 *
 * @param viewModel A instância do `HabitsViewModel` que gerencia o estado da UI.
 */
@Composable
fun HabitScreen(viewModel: HabitsViewModel) {
    // Coleta o fluxo de hábitos do ViewModel como um estado para a UI.
    val allHabits by viewModel.allHabits.collectAsState(initial = emptyList())

    var showAddHabitDialog by remember { mutableStateOf(false) }

    Column(modifier = Modifier.padding(16.dp)) {
        Text(
            text = "Your Daily Habits",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(16.dp))

        // Exibe a lista de hábitos ou uma mensagem se a lista estiver vazia.
        if (allHabits.isEmpty()) {
            Text(text = "No habits found. Add a new one!")
        } else {
            LazyColumn {
                items(allHabits) { habitWithDetails ->
                    // Calcula a contagem de conclusão e a sequência para cada hábito.
                    val totalCompletions = habitWithDetails.dailyCompletions.size
                    val streak = calculateStreak(habitWithDetails)

                    // Composable que exibe um único item de hábito.
                    HabitItem(
                        habit = habitWithDetails.habit,
                        totalCompletions = totalCompletions,
                        streak = streak,
                        onToggleCompletion = {
                            viewModel.toggleDailyCompletion(habitWithDetails.habit.id)
                        },
                        onDelete = {
                            viewModel.deleteHabitById(habitWithDetails.habit.id)
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Botão para adicionar um novo hábito.
        AddHabitButton(onClick = { showAddHabitDialog = true })

        // Se a caixa de diálogo estiver visível, a exibe.
        if (showAddHabitDialog) {
            AddHabitDialog(
                onDismissRequest = { showAddHabitDialog = false },
                onConfirm = { name, description ->
                    viewModel.insertHabit(Habit(name = name, description = description))
                    showAddHabitDialog = false
                }
            )
        }
    }
}

/**
 * Calcula a sequência (streak) de um hábito com base em suas conclusões diárias.
 *
 * @param habitWithDetails O objeto `HabitWithDetails` contendo as conclusões.
 * @return O valor da sequência.
 */
fun calculateStreak(habitWithDetails: HabitWithDetails): Int {
    if (habitWithDetails.dailyCompletions.isEmpty()) {
        return 0
    }

    // Ordena as conclusões por data de forma decrescente.
    val sortedCompletions = habitWithDetails.dailyCompletions.sortedByDescending { it.completionDate }
    var streak = 0
    var currentDate = Date()
    val calendar = java.util.Calendar.getInstance()

    for (completion in sortedCompletions) {
        // Zera a hora para comparar apenas a data.
        calendar.time = currentDate
        calendar.set(java.util.Calendar.HOUR_OF_DAY, 0)
        calendar.set(java.util.Calendar.MINUTE, 0)
        calendar.set(java.util.Calendar.SECOND, 0)
        calendar.set(java.util.Calendar.MILLISECOND, 0)
        val startOfToday = calendar.time

        calendar.time = completion.completionDate
        calendar.set(java.util.Calendar.HOUR_OF_DAY, 0)
        calendar.set(java.util.Calendar.MINUTE, 0)
        calendar.set(java.util.Calendar.SECOND, 0)
        calendar.set(java.util.Calendar.MILLISECOND, 0)
        val completionDate = calendar.time

        // Calcula a diferença em dias entre a data atual e a data de conclusão.
        val diffInMillies = startOfToday.time - completionDate.time
        val diffInDays = TimeUnit.DAYS.convert(diffInMillies, TimeUnit.MILLISECONDS)

        if (diffInDays.toInt() == streak) {
            streak++
        } else if (diffInDays.toInt() > streak) {
            // Se houver um "buraco", a sequência é quebrada.
            break
        }
    }
    return streak
}
