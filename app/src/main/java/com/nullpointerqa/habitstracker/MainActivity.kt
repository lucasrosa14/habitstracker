// Passo 9: Crie ou edite o arquivo MainActivity.kt no seu pacote principal

package com.nullpointerqa.habitstracker // Altere para o seu nome de pacote

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import java.util.Date

/**
 * A `MainActivity` é o ponto de entrada principal para a UI do aplicativo.
 * Ela é responsável por inicializar o `ViewModel` e observar os dados do banco de dados
 * para atualizar a interface de usuário.
 */
class MainActivity : ComponentActivity() {

    // Instância de acesso ao banco de dados e repositório.
    // O uso de `by lazy` garante que a inicialização só ocorra na primeira vez que for acessada.
    private val database by lazy { AppDatabase.getDatabase(this) }
    private val repository by lazy { HabitsRepository(database.habitDao()) }

    // Cria a instância do ViewModel usando a fábrica.
    // O `viewModels` é uma extensão KTX que facilita a criação do ViewModel.
    private val habitsViewModel: HabitsViewModel by viewModels {
        HabitsViewModel.HabitsViewModelFactory(repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Exemplo de uso: inserir um novo hábito no banco de dados.
        // Este é um exemplo simples para demonstrar a funcionalidade.
        // Na prática, você faria isso a partir de um botão ou formulário na sua UI.
        val newHabit = Habit(
            name = "Beber 8 copos de água",
            description = "Manter o corpo hidratado é importante para a saúde.",
            creationDate = Date()
        )

        // Chama a função do ViewModel para inserir o hábito.
        // O ViewModel lida com a lógica de negócio e as corrotinas (operações assíncronas).
        habitsViewModel.insert(newHabit)

        // Configura o conteúdo da tela usando Jetpack Compose.
        setContent {
            // Aplica o tema do Material Design 3.
            MaterialTheme {
                // `Surface` é um contêiner para a UI, com cor de fundo e elevação.
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Observa a lista de hábitos do ViewModel.
                    // O `collectAsState` é o equivalente Compose do `observe` para um Flow.
                    val habits by habitsViewModel.allHabits.collectAsState(initial = emptyList())

                    // Exemplo de como exibir os dados na tela.
                    // Você pode substituir este Text por seus próprios componentes de UI.
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        if (habits.isNotEmpty()) {
                            // Converte a lista de hábitos para uma string para exibição simples.
                            val habitNames = habits.map { it.name }.joinToString(", ")
                            Text(text = "Hábito(s) atualizado(s): $habitNames")
                        } else {
                            Text(text = "Nenhum hábito encontrado.")
                        }
                    }
                }
            }
        }
    }
}
