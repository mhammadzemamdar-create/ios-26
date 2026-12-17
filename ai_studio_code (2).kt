plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.ios26.launcher"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.ios26.launcher"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "26.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
}