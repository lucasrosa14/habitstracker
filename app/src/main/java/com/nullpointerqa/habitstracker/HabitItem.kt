// Passo 9: Crie ou substitua o conteúdo do arquivo `HabitItem.kt` no seu pacote principal.

package com.nullpointerqa.habitstracker // Altere para o seu nome de pacote

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import java.util.Date
import com.nullpointerqa.habitstracker.Habit // Importa a classe Habit

/**
 * Composable que representa um único item da lista de hábitos.
 *
 * @param habit O hábito a ser exibido.
 * @param onHabitCompleted Ação para ser executada quando o hábito é marcado como concluído.
 * @param onHabitDeleted Ação para ser executada quando o hábito é deletado.
 */
@Composable
fun HabitItem(
    habit: Habit,
    onHabitCompleted: (Habit) -> Unit,
    onHabitDeleted: (Habit) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f) // Faz com que a coluna ocupe o espaço restante.
            ) {
                Text(
                    text = habit.name,
                    style = MaterialTheme.typography.titleLarge
                )
                Text(
                    text = habit.description,
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = "Streak: ${habit.streak} dias",
                    style = MaterialTheme.typography.bodySmall
                )
            }
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = { onHabitCompleted(habit) }
                ) {
                    Text("Concluído")
                }
                Button(
                    onClick = { onHabitDeleted(habit) }
                ) {
                    Text("Deletar")
                }
            }
        }
    }
}

/**
 * Função de pré-visualização para a Composable HabitItem.
 */
@Preview(showBackground = true)
@Composable
fun HabitItemPreview() {
    HabitItem(
        habit = Habit(
            name = "Beber 2L de Água",
            description = "Manter o corpo hidratado diariamente.",
            creationDate = Date(),
            streak = 5,
            totalCompletions = 10
        ),
        onHabitCompleted = {},
        onHabitDeleted = {}
    )
}
