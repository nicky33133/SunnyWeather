package com.example.weatherjava.logic.network;

import com.example.weatherjava.SunnyWeatherApplication;
import com.example.weatherjava.logic.model.DailyResponse;
import com.example.weatherjava.logic.model.PlaceResponse;
import com.example.weatherjava.logic.model.RealtimeResponse;

import java.util.concurrent.CompletableFuture;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public final class SunnyWeatherNetwork {

    private static final PlaceService placeService;

    static {
        placeService=ServiceCreator.create(PlaceService.class);
    }
    private SunnyWeatherNetwork(){}

    public static CompletableFuture<PlaceResponse> searchPlaces(String query){
        return awaitCall(placeService.searchPlaces(query, SunnyWeatherApplication.TOKEN, "zh_CN"));
    }
    private static <T>CompletableFuture<T>awaitCall(Call<T>call){
        CompletableFuture<T> future=new CompletableFuture<>();
        call.enqueue(new Callback<T>() {
            @Override
            public void onResponse(Call<T> call, Response<T> response) {
                if (response.isSuccessful()){
                    T body=response.body();
                    if (body != null){
                        future.complete(body);
                    }else {
                        future.completeExceptionally(new RuntimeException("response body is null, url: "+call.request().url().toString()));
                    }
                }else {
                    String errorMsg="HTTP error: "+response.code()+" "+response.message()+", url: "+call.request().url().toString();
                    future.completeExceptionally(new RuntimeException(errorMsg));
                }
            }

            @Override
            public void onFailure(Call<T> call, Throwable t) {
                future.completeExceptionally(new RuntimeException("Network failure: "+t.getMessage()+", url: "+call.request().url().toString(), t));
            }
        });
        return future;
    }

     private static final WeatherService weatherService;
    static {
        weatherService=ServiceCreator.create(WeatherService.class);

    }

    public static CompletableFuture<DailyResponse>getDailyWeather(String lng,String lat){
        return awaitCall(weatherService.getDailyWeather(SunnyWeatherApplication.TOKEN, lng, lat));
    }

    public static CompletableFuture<RealtimeResponse> getRealtimeWeather(String lng, String lat) {
        return awaitCall(weatherService.getRealtimeWeather(SunnyWeatherApplication.TOKEN, lng, lat));
    }

}
