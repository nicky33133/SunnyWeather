package com.example.sunnyweather.logic.model

//封装RealtimeResponse.Realtime，错误，Realtime标红
data class Weather(val realtime: RealtimeResponse.Realtime, val daily: DailyResponse.Daily)

