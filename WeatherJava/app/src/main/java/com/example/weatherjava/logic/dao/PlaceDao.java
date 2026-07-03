package com.example.weatherjava.logic.dao;

import android.content.Context;
import android.content.SharedPreferences;

import com.example.weatherjava.SunnyWeatherApplication;
import com.example.weatherjava.logic.model.Place;
import com.google.gson.Gson;

public class PlaceDao {
    private static  final String PREF_NAME="sunny_weather";
    private PlaceDao(){}

    public static void savePlace(Place place){
        SharedPreferences prefs=getSharedPreferences();
        String json=new Gson().toJson(place);
        prefs.edit().putString("place",json).apply();
    }
    public static Place getSavePlace(){
        SharedPreferences prefs=getSharedPreferences();
        String placeJson= prefs.getString("place",null);
        if (placeJson==null){
            return null;
        }
        return new Gson().fromJson(placeJson,Place.class);
    }

    public static boolean isPlaceSaved(){
        SharedPreferences prefs=getSharedPreferences();
        return prefs.contains("place");
    }

    private static SharedPreferences getSharedPreferences(){
        Context context= SunnyWeatherApplication.getContext();
        return context.getSharedPreferences(PREF_NAME,Context.MODE_PRIVATE);
    }
}
