plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
    id("com.google.devtools.ksp")
}

android {
    namespace = "com.example.dentiaventura"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.dentiaventura"
        minSdk = 24
        targetSdk = 35
        versionCode = 2
        versionName = "2.0"

        // Base da API REST (precisa terminar com "/").
        // Troque SEU_USUARIO pelo dono do repositório no GitHub.
        buildConfigField(
            "String",
            "API_BASE_URL",
            "\"https://raw.githubusercontent.com/SEU_USUARIO/DentiAventura/main/api/\""
        )
    }

    buildFeatures {
        compose = true
        buildConfig = true
    }

    // Corrige o erro "Inconsistent JVM-target compatibility (1.8 vs 17)"
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
    implementation(platform("androidx.compose:compose-bom:2024.12.01"))
    implementation("androidx.activity:activity-compose:1.10.0")
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.material:material-icons-extended")

    // Navegação
    implementation("androidx.navigation:navigation-compose:2.8.5")

    // ViewModel + StateFlow na UI
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.7")
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.8.7")

    // Persistência local
    implementation("androidx.room:room-runtime:2.6.1")
    implementation("androidx.room:room-ktx:2.6.1")
    ksp("androidx.room:room-compiler:2.6.1")
    implementation("androidx.datastore:datastore-preferences:1.1.1")

    // REST + Coroutines
    implementation("com.squareup.retrofit2:retrofit:2.11.0")
    implementation("com.squareup.retrofit2:converter-gson:2.11.0")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.9.0")

    debugImplementation("androidx.compose.ui:ui-tooling")

    testImplementation("junit:junit:4.13.2")
}
