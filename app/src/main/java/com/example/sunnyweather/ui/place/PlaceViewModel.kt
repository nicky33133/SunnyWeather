package com.example.sunnyweather.ui.place

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.switchMap //导入扩展函数
import com.example.sunnyweather.logic.Repository
import com.example.sunnyweather.logic.model.Place

//定义ViewModel层
class PlaceViewModel: ViewModel() {
    private val searchLiveData= MutableLiveData<String>()

    val placeList = ArrayList<Place>() // ？被调用了，在加载碎片的类

    val placeLiveData = searchLiveData.switchMap{
        query-> Repository.searchPlaces(query)

    }

    fun searchPlaces(query: String){
        searchLiveData.value=query
    }

    fun savePlace(place: Place)= Repository.savePlace(place)
    fun getSavedPlace()= Repository.getSavedPlace()
    fun isPlaceSaved()= Repository.isPlaceSaved()

}
