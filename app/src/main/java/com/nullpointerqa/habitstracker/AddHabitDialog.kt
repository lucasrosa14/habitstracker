// Passo 9: Crie um novo arquivo Kotlin chamado `AddHabitDialog.kt` no seu pacote principal.

package com.nullpointerqa.habitstracker // Altere para o seu nome de pacote

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Composable que exibe um diálogo para adicionar um novo hábito.
 *
 * @param onDismissRequest Ação para ser executada quando o diálogo é descartado.
 * @param onConfirm Ação para ser executada quando o botão de confirmação é pressionado,
 * passando o nome e a descrição do novo hábito.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddHabitDialog(
    onDismissRequest: () -> Unit,
    onConfirm: (name: String, description: String) -> Unit
) {
    var habitName by remember { mutableStateOf("") }
    var habitDescription by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismissRequest,
        title = {
            Text(text = "Adicionar Novo Hábito")
        },
        text = {
            Column {
                TextField(
                    value = habitName,
                    onValueChange = { habitName = it },
                    label = { Text("Nome do Hábito") },
                    modifier = Modifier.fillMaxWidth()
                )
                TextField(
                    value = habitDescription,
                    onValueChange = { habitDescription = it },
                    label = { Text("Descrição") },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = { onConfirm(habitName, habitDescription) }
            ) {
                Text("Confirmar")
            }
        },
        dismissButton = {
            Button(
                onClick = onDismissRequest
            ) {
                Text("Cancelar")
            }
        }
    )
}
