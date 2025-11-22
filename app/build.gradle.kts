plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    // 1. CORRECTION DE L'ERREUR : compileSdk doit être >= 36
    // La version 36 est la plus récente au moment de cette réponse.
    compileSdk = 36

    namespace = "mg.example.monapp" // Remplacez par votre package

    defaultConfig {
        applicationId = "mg.example.monapp" // Remplacez par votre package
        minSdk = 24 // Conservez la version minimale que vous supportez
        targetSdk = 36 // Idéalement, targetSdk est égal à compileSdk
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildFeatures {
        // Le compilateur doit trouver ce flag pour générer la classe Binding
        viewBinding = true
        // Laissez dataBinding à true si vous l'avez mis
        // dataBinding = true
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

    // Configuration de compilation (Java 1.8 est la norme)
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    kotlinOptions {
        jvmTarget = "1.8"
    }
}

dependencies {

    // Dépendances de base et Kotlin
    implementation("androidx.core:core-ktx:1.13.1") // Mis à jour pour supporter compileSdk 36
    implementation("androidx.appcompat:appcompat:1.6.1")

    // UI composants pour notre application (RecyclerView, CardView, FAB)
    implementation("androidx.recyclerview:recyclerview:1.3.2")
    implementation("androidx.cardview:cardview:1.0.0")
    implementation("com.google.android.material:material:1.11.0")

    // Gestion des fragments et DialogFragment
    implementation("androidx.fragment:fragment-ktx:1.6.2")

    // Layout
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")

    // Tests (Laissez ces dépendances si elles étaient présentes)
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
}