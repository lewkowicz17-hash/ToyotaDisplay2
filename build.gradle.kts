plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "pl.nav2cluster"
    compileSdk = 34

    defaultConfig {
        applicationId = "pl.nav2cluster"
        minSdk = 26
        targetSdk = 34
        versionCode = 16
        versionName = "2.9"
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
}

dependencies {
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.media:media:1.7.0")
    implementation("androidx.car.app:app:1.4.0")
}
