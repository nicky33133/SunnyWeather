package com.example.weatherjava.logic.model;

import java.util.Objects;

public class Location {
    private String lng;
    private String lat;

    public Location(){}

    public Location(String lng,String lat){
        this.lng=lng;
        this.lat=lat;
    }
    public String getLng(){
        return lng;
    }

    public String getLat() {
        return lat;
    }

    public void setLng(String lng) {
        this.lng = lng;
    }

    public void setLat(String lat) {
        this.lat = lat;
    }

    @Override
    public String toString(){
        return "Location{"+"lng='"+lng+'\''+",lat='"+lat+'\''+'}';
    }

    @Override
    public boolean equals(Object o){
        if (this==o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Location location=(Location) o;
        return Objects.equals(lng,location.lng)&&
                Objects.equals(lat,location.lat);
    }

    @Override
    public int hashCode(){
        return Objects.hash(lng,lat);
    }
}
