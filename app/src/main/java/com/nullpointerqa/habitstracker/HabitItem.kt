// Passo 4: Atualize o arquivo `HabitItem.kt` no seu pacote principal.

package com.nullpointerqa.habitstracker // Altere para o seu nome de pacote

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nullpointerqa.habitstracker.ui.theme.HabitsTrackerTheme

/**
 * Composable que exibe um único item de hábito.
 *
 * @param habit O objeto `Habit` a ser exibido.
 * @param totalCompletions O número total de vezes que o hábito foi concluído.
 * @param streak O número de dias consecutivos que o hábito foi concluído.
 * @param onToggleCompletion Lambda para alternar o estado de conclusão do hábito.
 * @param onDelete Lambda para deletar o hábito.
 */
@Composable
fun HabitItem(
    habit: Habit,
    totalCompletions: Int,
    streak: Int,
    onToggleCompletion: () -> Unit,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFE0E0E0))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Seção de contagem de conclusões e sequência.
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .clip(CircleShape)
                    .background(Color(0xFFBDBDBD))
                    .padding(8.dp)
            ) {
                Text(
                    text = "$totalCompletions",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                Text(text = "Total", fontSize = 12.sp, color = Color.Black)
            }

            Spacer(modifier = Modifier.width(16.dp))

            // Seção de informações do hábito.
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = habit.name,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp
                )
                Text(
                    text = habit.description,
                    fontSize = 14.sp,
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Streak: $streak",
                    fontSize = 14.sp,
                    color = Color.Gray
                )
            }

            // Botão para alternar a conclusão.
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF4CAF50))
                    .clickable { onToggleCompletion() },
                contentAlignment = Alignment.Center
            ) {
                Text(text = "✅", fontSize = 24.sp)
            }

            Spacer(modifier = Modifier.width(8.dp))

            // Botão para deletar.
            Icon(
                imageVector = Icons.Default.Delete,
                contentDescription = "Delete Habit",
                tint = Color.Red,
                modifier = Modifier
                    .size(48.dp)
                    .clickable { onDelete() }
                    .padding(8.dp)
            )
        }
    }
}
