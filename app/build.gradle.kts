plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.ksp)
    alias(libs.plugins.navigation.safe.args)
    id("dagger.hilt.android.plugin")
}

android {
    namespace = "com.ajay.interviewprepapp"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        applicationId = "com.ajay.interviewprepapp"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

//        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        testInstrumentationRunner = "com.ajay.interviewprepapp.CustomTestRunner"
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
    buildFeatures {
        viewBinding = true
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)

    //Retrofit
    implementation(libs.retrofit)
    implementation(libs.retrofit.gson)

    //Navigation
    implementation(libs.navigation.fragment)
    implementation(libs.navigation.ui)

    //Hilt
    implementation(libs.hilt.android)
    implementation(libs.androidx.navigation.fragment.ktx)
    implementation(libs.androidx.navigation.ui.ktx)
    ksp(libs.hilt.compiler)
    implementation(libs.hilt.navigation.fragment)

    //LiveData
    implementation(libs.lifecycle.livedata)
    implementation(libs.lifecycle.viewmodel)

    //Coil
    implementation(libs.coil.kt)

    //Glide
    implementation(libs.glide)
    ksp(libs.glide.ksp)

    //Room
    implementation(libs.room.runtime)
    implementation(libs.room.ktx)
    ksp(libs.room.compiler)

    testImplementation(libs.junit)

    //Kotlinx Coroutine Test
    testImplementation(libs.kotlinx.coroutine.test)
    androidTestImplementation(libs.kotlinx.coroutine.test)

    //Core Testing
    testImplementation(libs.core.testing)

    //Hilt Testing
    androidTestImplementation(libs.hilt.android)
    androidTestImplementation(libs.hilt.android.testing)
    kspAndroidTest(libs.hilt.compiler)

    debugImplementation(libs.fragment.testing)

    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}