plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "br.com.henriquepereira.lego19"
    compileSdk = 35
    defaultConfig {
        applicationId = "br.com.henriquepereira.lego19"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "1.0-test"
    }
    buildTypes {
        debug {
            applicationIdSuffix = ".debug"
            versionNameSuffix = "-debug"
        }
        release { isMinifyEnabled = false }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
}
