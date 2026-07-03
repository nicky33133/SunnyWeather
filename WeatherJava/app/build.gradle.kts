plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.weatherjava"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.weatherjava"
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
}

dependencies {
    //  @SerializedName的使用，配合Gson
    implementation("com.google.code.gson:gson:2.10.1")
    //retrofit依赖
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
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

    //使用了全限定名 new androidx.arch.core.util.Function<...>()
    implementation("androidx.arch.core:core-common:2.2.0")



    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}