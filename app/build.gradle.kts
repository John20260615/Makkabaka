plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "com.john20260615.makkabaka"
    compileSdk = 35
    buildTypes {\n        getByName("release") {\n            signingConfig = signingConfigs.getByName("debug")\n            isMinifyEnabled = false\n        }\n    }\n    defaultConfig {
        applicationId = "com.john20260615.makkabaka"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "0.1.0"
    }
}
