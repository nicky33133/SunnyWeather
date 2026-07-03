package com.example.weatherjava.logic.model;

import java.util.List;
import java.util.Objects;

public class PlaceResponse {
    private String status;
    private List<Place> places;

    public PlaceResponse(){}

    public PlaceResponse(String status,List<Place> places){
        this.status=status;
        this.places=places;
    }

    public String getStatus(){
        return status;
    }
    public void setStatus(String status){
        this.status=status;
    }
    public List<Place> getPlaces(){
        return places;
    }

    public void setPlaces(List<Place> places){
        this.places=places;
    }


    @Override
    public String toString(){
        return "PlaceResponse{"+"status='"+status+'\''+",places="+places+'}';
    }

    @Override
    public boolean equals(Object o){
        if (this==o)return true;
        if (o==null || getClass() != o.getClass()) return false;
        PlaceResponse that =(PlaceResponse) o;
        return Objects.equals(status,that.status)&& Objects.equals(places,that.places);

    }

    @Override
    public int hashCode(){
        return Objects.hash(status,places);
    }


}