// Este arquivo contém o componente AddHabitButton.

package com.nullpointerqa.habitstracker // Altere para o seu nome de pacote

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nullpointerqa.habitstracker.ui.theme.HabitsTrackerTheme

/**
 * Composable que exibe um botão para adicionar um novo hábito.
 *
 * @param onClick A função lambda a ser executada quando o botão é clicado.
 */
@Composable
fun AddHabitButton(onClick: () -> Unit) {
    FloatingActionButton(
        onClick = onClick,
        modifier = Modifier.padding(16.dp)
    ) {
        Icon(
            imageVector = Icons.Default.Add,
            contentDescription = "Adicionar Hábito"
        )
    }
}

/**
 * Visualização de pré-lançamento para o componente AddHabitButton.
 */
@Preview(showBackground = true)
@Composable
fun AddHabitButtonPreview() {
    HabitsTrackerTheme {
        AddHabitButton(onClick = {})
    }
}
