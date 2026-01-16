plugins {
    id("com.android.application")
    id("kotlin-android")
    id("dev.flutter.flutter-gradle-plugin") // Flutter plugin
}

android {
    namespace = "com.example.fb_clone"
    compileSdk = 34 // Or use flutter.compileSdkVersion if you like

    defaultConfig {
        applicationId = "com.example.fb_clone"
        minSdk = flutter.minSdkVersion // Flutter default
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = JavaVersion.VERSION_17.toString()
    }

    buildTypes {
        release {
            signingConfig = signingConfigs.getByName("debug")
        }
    }
}

flutter {
    source = "../.."
}

// Firebase plugin — Kotlin DSL style
apply(plugin = "com.google.gms.google-services")
