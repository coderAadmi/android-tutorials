import org.jetbrains.kotlin.buildtools.api.arguments.enums.JvmTarget

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    kotlin("plugin.serialization") version "2.3.0"
}

android {
    namespace = "com.callmeprady.androidtutorials"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        applicationId = "com.callmeprady.androidtutorials"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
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

    kotlin {
        jvmToolchain(11) // Sets both Java and Kotlin to use JDK 11
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)


    //nav
    implementation("androidx.navigation3:navigation3-runtime:1.1.0-alpha01")
    implementation("androidx.navigation3:navigation3-ui:1.1.0-alpha01")

    //constraint-layout
    implementation("androidx.constraintlayout:constraintlayout-compose-android:1.1.1")
    implementation(libs.androidx.compose.runtime)

    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.9.0")

    implementation("com.squareup.retrofit2:retrofit:3.0.0")

    // JSON Converter (e.g., Gson)
    implementation("com.squareup.retrofit2:converter-gson:3.0.0")

    implementation("com.squareup.okhttp3:okhttp:5.3.0")
    implementation(libs.androidx.constraintlayout)

    //stripe
    implementation("com.stripe:stripe-android:22.8.1")
    // Include the financial connections SDK to support US bank account as a payment method
    implementation("com.stripe:financial-connections:22.8.1")
    implementation(libs.androidx.compose.material3.window.size.class1)
    implementation(libs.androidx.compose.adaptive)
    implementation(libs.androidx.compose.foundation.layout)


    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
}