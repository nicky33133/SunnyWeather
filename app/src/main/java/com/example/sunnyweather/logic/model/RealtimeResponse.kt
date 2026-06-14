package com.example.sunnyweather.logic.model

import com.google.gson.annotations.SerializedName


//数据模型 实时天气
data class RealtimeResponse(val status:String,val result: Result) {
//RealtimeResponse 文件中 Realtime 是顶层类，所以引用时只需 Realtime
    //不需要RealtimeResponse 文件中 Realtime 是顶层类，所以引用时只需 Realtime


data class Result(val realtime:Realtime)

data class Realtime(val skycon: String, val temperature: Float,
                    @SerializedName("air_quality") val airQuality: AirQuality)


data class AirQuality(val aqi:AQI)

data class AQI(val chn: Float)
}