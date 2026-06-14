package com.example.sunnyweather.ui.weather

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.switchMap
import com.example.sunnyweather.logic.Repository
import com.example.sunnyweather.logic.model.Location

//定义ViewModel层
class WeatherViewModel: ViewModel() {
    private val locationLiveData= MutableLiveData<Location>()

    var locationLng=""
    var locationLat=""
    var placeName=""
    val weatherLiveData = locationLiveData.switchMap {//观察这个locationLiveData对象
        location ->
        Repository.refreshWeather(location.lng,location.lat)
    }

    fun refreshWeather(lng: String,lat: String){
        //将传入的经纬度参数封装成一个Location对象后赋值给locationLiveData对象
        locationLiveData.value= Location(lng,lat)
    }
}