plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
}

android {
    namespace = "com.example.sunnyweather"
    compileSdk {
        version = release(36)
    }

    buildFeatures {
        viewBinding = true
    }

    defaultConfig {
        applicationId = "com.example.sunnyweather"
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
    kotlinOptions {
        jvmTarget = "11"
    }
}

dependencies {

    //  @SerializedName的使用，配合Gson
    implementation("com.google.code.gson:gson:2.10.1")
    //retrofit依赖
    implementation("com.squareup.retrofit2:retrofit:2.6.1")
    // 可选：Gson 转换器（用于解析 JSON 为 PlaceResponse）
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")
    //livedata
    implementation("androidx.lifecycle:lifecycle-livedata-ktx:2.2.0")
    implementation("androidx.lifecycle:lifecycle-extensions:2.2.0")
    //recyclerView
    implementation("androidx.recyclerview:recyclerview:1.4.0")
    //cardCornerRadius
    implementation("androidx.cardview:cardview:1.0.0")

    //日志打印器
    implementation("com.squareup.okhttp3:logging-interceptor:4.12.0")

    //SwipeRefreshLayout控件
    implementation("androidx.swiperefreshlayout:swiperefreshlayout:1.0.0")

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}