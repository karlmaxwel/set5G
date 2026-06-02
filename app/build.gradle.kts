plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.set5g"
    compileSdk = 37

    defaultConfig {
        applicationId = "com.example.set5g"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro",
            )
        }
    }
}

dependencies {
}