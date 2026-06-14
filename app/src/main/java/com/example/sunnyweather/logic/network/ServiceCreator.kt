package com.example.sunnyweather.logic.network

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import okio.Okio
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

//Retrofit构建器,其实是写网络请求的根路径，因为前面写了相对路径
//这里是11.6.3的内容
object ServiceCreator {

//    val loggingInterceptor= HttpLoggingInterceptor().apply {
//        level= HttpLoggingInterceptor.Level.BODY
//    }
//    val okHttpClient= OkHttpClient.Builder()
//        .addInterceptor(loggingInterceptor)
//        .build()
//
//    private const val BASE_URL="https://api.caiyunapp.com/"
//    val retrofit= Retrofit.Builder()
//        .baseUrl(BASE_URL)
//        .client(okHttpClient)
//        .addConverterFactory(GsonConverterFactory.create())
//        .build()

//    private const val BASE_URL="https://api.caiyunapp.com/"
//
//    val loggingInterceptor= HttpLoggingInterceptor().apply {
//        level= HttpLoggingInterceptor.Level.BODY
//    }
//    val okHttpClient= OkHttpClient.Builder()
//        .addInterceptor(loggingInterceptor)
//        .build()
//
//    val retrofit= Retrofit.Builder()
//        .baseUrl(BASE_URL)
//        .client(okHttpClient)
//        .addConverterFactory(GsonConverterFactory.create())
//        .build()



//    val loggingInterceptor= HttpLoggingInterceptor().apply {
//        level= HttpLoggingInterceptor.Level.BODY
//    }
//    val okHttpClient= OkHttpClient.Builder()
//        .addInterceptor(loggingInterceptor)
//        .build()
//
//    val retrofit= Retrofit.Builder()
//        .baseUrl(BASE_URL)
//        .client(okHttpClient)
//        .addConverterFactory(GsonConverterFactory.create())
//        .build()
//

// val loggingInterceptor= HttpLoggingInterceptor().apply {
//     level= HttpLoggingInterceptor.Level.BODY
//
// }
//val okHttpClient= OkHttpClient.Builder()
//    .addInterceptor(loggingInterceptor)
//    .build()
//
//    val retrofit= Retrofit.Builder()
//        .baseUrl(BASE_URL)
//        .client(okHttpClient)
//        .addConverterFactory(GsonConverterFactory.create())
//        .build()


    val loggingInterceptor= HttpLoggingInterceptor().apply {
        level= HttpLoggingInterceptor.Level.BODY
    }
    val okHttpClient= OkHttpClient.Builder()
        .addInterceptor(loggingInterceptor)
        .build()
    private const val BASE_URL="https://api.caiyunapp.com/"
    val retrofit= Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    fun <T>create(serviceClass:Class<T>):T=retrofit.create(serviceClass)

    inline fun <reified T>create():T=create(T::class.java)
}