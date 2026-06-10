package com.example.sunnyweather.logic.network
import retrofit2.Call//正确导入
//import android.telecom.Call//而不是导入这个
import com.example.sunnyweather.SunnyWeatherApplication
import com.example.sunnyweather.logic.model.PlaceResponse
import retrofit2.http.GET
import retrofit2.http.Query

//城市搜索API的Retrofit接口
interface PlaceService {
    //地址
    @GET("v2/place?token=${SunnyWeatherApplication.TOKEN}&lang=zh_CN")

    //query参数是需要动态指定，用@Query注解的方式来进行实现
    fun searchPlaces(@Query("query")query: String): Call<PlaceResponse>
}