// Passo 5: Atualize o arquivo `HabitScreen.kt` com este código.

package com.nullpointerqa.habitstracker // Altere para o seu nome de pacote

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Card
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.nullpointerqa.habitstracker.ui.theme.HabitsTrackerTheme
import java.util.Date

/**
 * A tela principal que exibe a lista de hábitos do usuário.
 *
 * @param viewModel O ViewModel que gerencia os dados da UI.
 */
@Composable
fun HabitScreen(
    // Injetamos o ViewModel usando o `viewModel()` do Compose, o que garante que ele
    // sobreviva às mudanças de configuração.
    viewModel: HabitViewModel = viewModel(factory = HabitsViewModelFactory(
        (viewModel()).repository
    ))
) {
    // Coleta a lista de hábitos do StateFlow do ViewModel.
    // O `by` delega a propriedade, e o `collectAsState` re-componibiliza a UI
    // sempre que a lista de hábitos muda.
    val allHabits by viewModel.allHabits.collectAsState()

    // O Scaffold é um layout que implementa a estrutura básica do Material Design,
    // com uma barra superior, um botão de ação flutuante, e o conteúdo principal.
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = stringResource(R.string.app_name)) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {
                // TODO: Adicionar lógica de navegação para a tela de adicionar hábito
                viewModel.insertHabit(Habit(name = "Novo Hábito", description = "Nova Descrição", creationDate = Date()))
            }) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = stringResource(R.string.add_habit_icon_description)
                )
            }
        }
    ) { innerPadding ->
        // O `LazyColumn` exibe a lista de hábitos de forma eficiente,
        // compondo apenas os itens que estão visíveis na tela.
        LazyColumn(
            modifier = Modifier
                .padding(innerPadding) // Adiciona o padding fornecido pelo Scaffold
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // O `items` da LazyColumn mapeia a lista de dados para a UI.
            items(allHabits) { habitWithDetails ->
                HabitItem(habitWithDetails = habitWithDetails)
            }
        }
    }
}

/**
 * Um item de lista individual para exibir um hábito.
 *
 * @param habitWithDetails O objeto do hábito a ser exibido com detalhes.
 */
@Composable
fun HabitItem(habitWithDetails: HabitWithDetails) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .clickable {
                // TODO: Adicionar lógica para lidar com o clique no item (e.g., ir para a tela de detalhes)
            }
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                modifier = Modifier.weight(1f) // Ocupa o espaço restante
            ) {
                Text(
                    text = habitWithDetails.habit.name,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = habitWithDetails.habit.description,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(text = "Streak: ${habitWithDetails.streak}")
                Text(text = "Completions: ${habitWithDetails.totalCompletions}")
            }
            // TODO: Adicionar um Checkbox ou outro elemento para marcar a conclusão do hábito
        }
    }
}

/**
 * Preview da tela principal para visualização no Android Studio.
 */
@Preview(showBackground = true)
@Composable
fun HabitScreenPreview() {
    HabitsTrackerTheme {
        // Exibe o `HabitScreen` no modo de pré-visualização.
        HabitScreen()
    }
}
