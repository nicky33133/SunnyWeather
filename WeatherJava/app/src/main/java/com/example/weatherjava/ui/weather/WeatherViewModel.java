package com.example.weatherjava.ui.weather;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModel;

import com.example.weatherjava.logic.Repository;
import com.example.weatherjava.logic.model.Location;
import com.example.weatherjava.logic.model.Place;
import com.example.weatherjava.logic.model.Result;
import com.example.weatherjava.logic.model.Weather;

import java.util.List;

import kotlin.jvm.functions.Function1;

public class WeatherViewModel extends ViewModel {

    private final MutableLiveData<Location> locationLiveData=new MutableLiveData<>();


    private String locationLng="";
    private String locationLat="";
    private String placeName="";


    private  LiveData<Result<Weather>> weatherLiveData;
    //标记

    public WeatherViewModel(){

        //标记
     weatherLiveData = Transformations.switchMap(locationLiveData,
                location -> Repository.refreshWeather(location.getLng(), location.getLat())
        );
    }
    public LiveData<Result<Weather>>getWeatherLiveData(){
        return weatherLiveData;
    }

    public String getLocationLng() {
        return locationLng;
    }

    public void setLocationLng(String locationLng) {
        this.locationLng = locationLng;
    }

    public String getLocationLat() {
        return locationLat;
    }

    public void setLocationLat(String locationLat) {
        this.locationLat = locationLat;
    }

    public String getPlaceName(){
        return placeName;
    }
    public void setPlaceName(String placeName){
        this.placeName=placeName;
    }


    public void refreshWeather(String lng,String lat){
        locationLiveData.setValue(new Location(lng,lat));
    }


}
