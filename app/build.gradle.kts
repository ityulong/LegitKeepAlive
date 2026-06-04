plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
}

val libraryVersion = providers.gradleProperty("VERSION_NAME").get()

android {
    namespace = "com.ght.keepalive"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.ght.keepalive"
        minSdk = 26
        targetSdk = 34
        versionCode = 1
        versionName = libraryVersion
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
}

dependencies {
    implementation(project(":keepalive-core"))
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
}
