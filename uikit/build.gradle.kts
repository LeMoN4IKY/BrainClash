plugins {
    alias(libs.plugins.android.library)
    // это добавляем
    alias ( libs.plugins.kotlin.compose )
}

android {
    namespace = "com.example.uikit"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        minSdk = 26

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    // это добавляем
    buildFeatures {
        compose = true
    }

}

dependencies {
    // это добавляем
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.camera.core)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.material3)
    implementation("androidx.compose.material:material-icons-extended:1.7.8")


    //для превью
    implementation(libs.androidx.compose.ui.tooling.preview)
    debugImplementation(libs.androidx.compose.ui.tooling)







    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.compose.ui.tooling.preview.android)
    implementation(libs.androidx.core.ktx)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
}