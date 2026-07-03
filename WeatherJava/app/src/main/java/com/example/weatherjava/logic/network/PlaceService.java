package com.example.weatherjava.logic.network;

import com.example.weatherjava.logic.model.PlaceResponse;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface PlaceService {
    @GET("v2/place")
    Call<PlaceResponse> searchPlaces(@Query("query") String query, @Query("token") String token, @Query("lang") String lang);
}
