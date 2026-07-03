package com.example.weatherjava;

import android.app.Application;
import android.content.Context;

import com.example.weatherjava.logic.Repository;

public class SunnyWeatherApplication extends Application {
    private static Context context;

    public static final String TOKEN="ehjFFJYW9sVTiBgW";

    @Override
    public void onCreate(){
        super.onCreate();
        context=getApplicationContext();
    }

    @Override
    public void onTerminate() {
        super.onTerminate();
        Repository.shutdown();
    }

    public static Context getContext(){
        return context;
    }

}
