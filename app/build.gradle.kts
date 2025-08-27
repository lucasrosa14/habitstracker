// Este arquivo contém as configurações de build para o seu módulo de aplicativo (app).
plugins {
    // Esses plugins são declarados sem a versão ou 'apply false'.
    // A versão é gerenciada no arquivo 'build.gradle.kts' da raiz.
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    // Trocamos o 'kotlin-kapt' para 'com.google.devtools.ksp' para evitar problemas de compatibilidade
    // com as novas versões do Kotlin. O KSP é mais moderno e rápido que o kapt.
    id("com.google.devtools.ksp")
    // Este novo plugin é NECESSÁRIO para que o Jetpack Compose funcione com as novas versões do Kotlin.
    id("org.jetbrains.kotlin.plugin.compose")

}

android {
    namespace = "com.nullpointerqa.habitstracker"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.nullpointerqa.habitstracker"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(libs.androidx.room.common.jvm)
    // --- Dependências do Room ---
    val room_version = "2.7.2" // Use a versão 2.7.2, que você já estava usando.
    // room-runtime: O código principal do Room que será executado em tempo de execução.
    implementation("androidx.room:room-runtime:$room_version")

    // room-compiler: O compilador do Room que processa as anotações.
    // Trocamos 'kapt' por 'ksp' aqui também para corresponder ao plugin.
    ksp("androidx.room:room-compiler:$room_version")

    // room-ktx: As extensões Kotlin do Room para Coroutines e Flow.
    implementation("androidx.room:room-ktx:$room_version")

    // Outras dependências padrão do Android Studio
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)

    // Dependências de teste
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)

    // Outras dependências úteis
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.9.2")
    implementation("androidx.lifecycle:lifecycle-livedata-ktx:2.8.4")
    implementation("androidx.work:work-runtime-ktx:2.10.3")  // Para notificações agendadas
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.4") // ou a versão mais recente

}
