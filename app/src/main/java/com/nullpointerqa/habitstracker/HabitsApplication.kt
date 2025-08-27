package com.nullpointerqa.habitstracker // Altere para o seu nome de pacote

import android.app.Application

/**
 * Classe da aplicação que gerencia a criação de singletons para o banco de dados e o repositório.
 * Isso permite que essas instâncias sejam injetadas em outros componentes.
 */
class HabitsApplication : Application() {

    // Cria um singleton para a instância do banco de dados Room.
    // O 'by lazy' garante que o banco de dados só será criado na primeira vez que for acessado.
    val database by lazy { HabitsDatabase.getDatabase(this) }

    // Cria um singleton para o repositório, passando o DAO do banco de dados como argumento.
    val repository by lazy { HabitsRepository(database.habitDao()) }
}
