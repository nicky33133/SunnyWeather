package com.example.sunnyweather

import android.annotation.SuppressLint
import android.app.Application
import android.content.Context

class SunnyWeatherApplication: Application() {
    companion object{
        @SuppressLint("StaticFieldLeak") //忽略泄露的警告
        lateinit var context: Context      //全局Context
        const val TOKEN="ehjFFJYW9sVTiBgW" //彩云天气令牌值

    }

    override fun onCreate() {
        super.onCreate()
        context=applicationContext
    }
}