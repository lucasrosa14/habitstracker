plugins {
    // Altere a versão para a que o seu projeto está usando. Pela imagem, a versão do plugin kotlin.android é 2.0.21.
    id("com.android.application") version "8.12.1" apply false
    id("org.jetbrains.kotlin.android") version "2.0.21" apply false
    // Esta linha é a solução para o erro.
    id("com.google.devtools.ksp") version "2.0.21-1.0.26" apply false
    id("org.jetbrains.kotlin.plugin.compose") version "2.0.21" apply false
}