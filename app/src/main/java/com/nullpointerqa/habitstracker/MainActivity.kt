// Passo 2: Atualize o arquivo `MainActivity.kt` no seu pacote principal.

package com.nullpointerqa.habitstracker // Altere para o seu nome de pacote

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.nullpointerqa.habitstracker.ui.theme.HabitsTrackerTheme

class MainActivity : ComponentActivity() {

    // Inicializa a instância do banco de dados e o DAO.
    private val database by lazy { HabitsDatabase.getDatabase(this) }
    private val repository by lazy { HabitsRepository(database.habitDao()) }
    private val viewModel: HabitsViewModel by viewModels {
        HabitsViewModelFactory(repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            HabitsTrackerTheme {
                // Uma superfície de contêiner usando a cor de 'background' do tema
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    HabitScreen(viewModel)
                }
            }
        }
    }
}
