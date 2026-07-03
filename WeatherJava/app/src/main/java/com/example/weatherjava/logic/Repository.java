package com.example.weatherjava.logic;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.weatherjava.logic.dao.PlaceDao;
import com.example.weatherjava.logic.model.DailyResponse;
import com.example.weatherjava.logic.model.Place;
import com.example.weatherjava.logic.model.PlaceResponse;
import com.example.weatherjava.logic.model.RealtimeResponse;
import com.example.weatherjava.logic.model.Result;
import com.example.weatherjava.logic.model.Weather;
import com.example.weatherjava.logic.network.SunnyWeatherNetwork;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class Repository {
    private static final ExecutorService executor= Executors.newSingleThreadExecutor();

    private Repository(){}

    public static void shutdown() {
        executor.shutdown();
    }

    public static LiveData<Result<List<Place>>> searchPlaces(String query){

        MutableLiveData<Result<List<Place>>> liveData=new MutableLiveData<>();

        executor.execute(new Runnable() {
            @Override
            public void run() {
                try{

                    PlaceResponse response=SunnyWeatherNetwork.searchPlaces(query).get();
                    if ("ok".equals(response.getStatus())){
                        List<Place>places=response.getPlaces();
                        Result<List<Place>> result=Result.success(places);
                        liveData.postValue(result);
                    }else {
                        String errorMsg="response status is "+response.getStatus();
                        Result<List<Place>>result=Result.failure(new RuntimeException(errorMsg));
                        liveData.postValue(result);
                    }
                }catch (Exception e){
                    Result<List<Place>>result=Result.failure(e);
                    liveData.postValue(result);
                }
            }
        });
        return liveData;
    }



    public static LiveData<Result<Weather>> refreshWeather(String lng,String lat){
        MutableLiveData<Result<Weather>> liveData=new MutableLiveData<>();
        executor.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    RealtimeResponse realtimeResponse=SunnyWeatherNetwork.getRealtimeWeather(lng, lat).get();
                    if (!"ok".equals(realtimeResponse.getStatus())){
                        String errorMsg="realtime response status is "+realtimeResponse.getStatus();
                        Result<Weather>result=Result.failure(new RuntimeException(errorMsg));
                        liveData.postValue(result);
                        return;
                    }

                    Thread.sleep(1200);

                    DailyResponse dailyResponse=SunnyWeatherNetwork.getDailyWeather(lng, lat).get();

                    if ("ok".equals(dailyResponse.getStatus())){
                        Weather weather=new Weather(realtimeResponse.getResult().getRealtime(), dailyResponse.getResult().getDaily());
                        Result<Weather>result=Result.success(weather);
                        liveData.postValue(result);
                    }else {
                        String errorMsg="daily response status is "+dailyResponse.getStatus();
                        Result<Weather>result=Result.failure(new RuntimeException(errorMsg));
                        liveData.postValue(result);
                    }
                } catch (Exception e) {
                    Result<Weather>result=Result.failure(e);
                    liveData.postValue(result);
                }
            }
        });
        return liveData;
    }

    public static void  savePlace(Place place){
        PlaceDao.savePlace(place);
    }
    public static Place getSavedPlace(){
        return PlaceDao.getSavePlace();
    }

    public static boolean isPlaceSaved(){
        return PlaceDao.isPlaceSaved();
    }

}
