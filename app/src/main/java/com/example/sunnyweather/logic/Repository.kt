package com.example.sunnyweather.logic

import androidx.lifecycle.liveData
import com.example.sunnyweather.logic.dao.PlaceDao
import com.example.sunnyweather.logic.model.Place
import com.example.sunnyweather.logic.model.Weather
import com.example.sunnyweather.logic.network.SunnyWeatherNetwork
import kotlinx.coroutines.Dispatchers

//仓库层//这里涉及LiveData,
object Repository {
    fun searchPlaces(query: String?) = liveData(Dispatchers.IO) {
        val result = try {
            if (query.isNullOrBlank()) {
                emit(Result.failure<List<Place>>(RuntimeException("query is null or blank")))
                return@liveData
            }
            val placeResponse = SunnyWeatherNetwork.searchPlace(query)
            if (placeResponse.status == "ok") {
                val places = placeResponse.places
                Result.success(places)
            } else {
                Result.failure(RuntimeException("response status is ${placeResponse.status}"))
            }
        } catch (e: Exception) {
            Result.failure<List<Place>>(e)
        }
        emit(result)
    }

    //刷新天气信息。
    fun refreshWeather(lng: String, lat: String) = liveData(Dispatchers.IO) {
        val result = try {
            val realtimeResponse = SunnyWeatherNetwork.getRealtimeWeather(lng, lat)
            Thread.sleep(1000)
            if (realtimeResponse.status != "ok") {
                Result.failure(RuntimeException("realtime response status is ${realtimeResponse.status}"))
            } else {
                val dailyResponse = SunnyWeatherNetwork.getDailyWeather(lng, lat)
                if (dailyResponse.status == "ok") {
                    val weather = Weather(realtimeResponse.result.realtime, dailyResponse.result.daily)
                    Result.success(weather)
                } else {
                    Result.failure(RuntimeException("daily response status is ${dailyResponse.status}"))
                }
            }
        } catch (e: Exception) {
            Result.failure<Weather>(e)
        }
        emit(result)//emit()方法将包装的结果发射出去
    }

    fun savePlace(place: Place)= PlaceDao.savePlace(place)
    fun getSavedPlace()= PlaceDao.getSavedPlace()
    fun isPlaceSaved()= PlaceDao.isPlaceSaved()

}