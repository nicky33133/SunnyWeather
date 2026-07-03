package com.example.weatherjava.logic.network;

import com.example.weatherjava.logic.model.DailyResponse;
import com.example.weatherjava.logic.model.RealtimeResponse;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface WeatherService {
    @GET("v2.5/{token}/{lng},{lat}/realtime.json")
    Call<RealtimeResponse> getRealtimeWeather(@Path("token") String token, @Path("lng") String lng, @Path("lat") String lat);
    
    @GET("v2.5/{token}/{lng},{lat}/daily.json")
    Call<DailyResponse> getDailyWeather(@Path("token") String token, @Path("lng") String lng, @Path("lat") String lat);
}
