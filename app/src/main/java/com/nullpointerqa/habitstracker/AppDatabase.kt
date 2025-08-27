// Passo 5: Crie um novo arquivo Kotlin chamado `AppDatabase.kt`

package com.nullpointerqa.habitstracker // Altere para o seu nome de pacote

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.nullpointerqa.habitstracker.Habit // Importa a entidade Habit
import com.nullpointerqa.habitstracker.DailyCompletion // Importa a entidade DailyCompletion
import com.nullpointerqa.habitstracker.HabitDao // Importa a interface HabitDao
import kotlinx.coroutines.CoroutineScope

/**
 * Classe abstrata do banco de dados Room.
 * @Database: Anotação que define as entidades (tabelas) e a versão do banco de dados.
 * @TypeConverters: Usado para converter tipos de dados complexos que o Room não suporta nativamente, como `Date`.
 */
@Database(
    entities = [Habit::class, DailyCompletion::class],
    version = 1,
    exportSchema = false // Por enquanto, definimos como false para evitar a exportação do esquema.
)
abstract class AppDatabase : RoomDatabase() {

    // O Room irá gerar a implementação dessa interface para nós.
    abstract fun habitDao(): HabitDao

    companion object {
        // A instância do banco de dados. @Volatile garante que o valor seja
        // atualizado em todas as threads imediatamente.
        @Volatile
        private var INSTANCE: AppDatabase? = null

        /**
         * Retorna a instância única do banco de dados.
         * Usa o padrão Singleton para garantir que apenas uma instância do banco de dados
         * seja criada em toda a aplicação.
         */
        fun getDatabase(context: Context): AppDatabase {
            // Se a instância não for nula, retorne-a; caso contrário, crie o banco de dados.
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "habit_database" // Nome do seu banco de dados
                ).build()
                INSTANCE = instance
                // Retorna a instância do banco de dados
                instance
            }
        }
    }
}
