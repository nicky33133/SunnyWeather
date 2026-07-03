package com.example.weatherjava.ui.place;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModel;

import com.example.weatherjava.logic.Repository;
import com.example.weatherjava.logic.model.Place;
import com.example.weatherjava.logic.model.Result;

import java.util.ArrayList;
import java.util.List;

public class PlaceViewModel extends ViewModel {
    private final MutableLiveData<String> searchLiveData = new MutableLiveData<>();
    private final ArrayList<Place> placeList = new ArrayList<>();

    public LiveData<Result<List<Place>>> placeLiveData = Transformations.switchMap(
            searchLiveData,
            query -> Repository.searchPlaces(query)
    );

    public LiveData<Result<List<Place>>> getPlaceLiveData() {
        return placeLiveData;
    }

    public ArrayList<Place> getPlaceList() {
        return placeList;
    }

    public void searchPlaces(String query) {
        searchLiveData.setValue(query);
    }

    public void savePlace(Place place) {
        Repository.savePlace(place);
    }

    public Place getSavedPlace() {
        return Repository.getSavedPlace();
    }

    public boolean isPlaceSaved() {
        return Repository.isPlaceSaved();
    }

}