package com.nullpointerqa.habitstracker // Altere para o seu nome de pacote

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

/**
 * Classe principal do banco de dados que define a configuração e fornece acesso ao DAO.
 * @Database: Anotação que marca a classe como um banco de dados Room.
 * entities: Lista as entidades que pertencem a este banco de dados.
 * version: A versão do seu esquema de banco de dados.
 * exportSchema: Define se o esquema será exportado para um arquivo, útil para migrações.
 * @TypeConverters: Informa ao Room como converter tipos complexos (como a classe Date) para que possam ser armazenados.
 */
@Database(
    entities = [Habit::class, DailyCompletion::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class) // Usamos nosso próprio conversor para o tipo Date
abstract class HabitsDatabase : RoomDatabase() {

    // O Room irá gerar a implementação deste método para nos dar acesso ao DAO.
    abstract fun habitDao(): HabitDao

    companion object {
        // A anotação @Volatile garante que o valor seja sempre atualizado na memória principal e visível
        // para todas as threads. Isso previne problemas de concorrência.
        @Volatile
        private var Instance: HabitsDatabase? = null

        /**
         * Retorna a instância única do banco de dados. Se a instância ainda não existe, ela é criada.
         * O uso de um 'singleton' garante que apenas uma instância do banco de dados seja aberta por vez,
         * o que é uma prática recomendada para evitar problemas de desempenho.
         */
        fun getDatabase(context: Context): HabitsDatabase {
            return Instance ?: synchronized(this) {
                Room.databaseBuilder(
                    context,
                    HabitsDatabase::class.java,
                    "habit_database"
                )
                    // Adiciona a fallbackToDestructiveMigration para simplificar o desenvolvimento.
                    // Em produção, você deve implementar um método de migração para manter os dados do usuário.
                    .fallbackToDestructiveMigration()
                    .build()
                    .also { Instance = it }
            }
        }
    }
}
