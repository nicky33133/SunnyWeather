package com.example.weatherjava.logic.model;

import com.google.gson.annotations.SerializedName;

import java.util.Objects;

public class Place {
    private String name;
    private Location location;

    @SerializedName("formatted_address")
    private String address;

    public Place(){}

    public Place(String name,Location location,String address){
        this.name=name;
        this.location=location;
        this.address=address;
    }

    public void setName(String name){
        this.name=name;
    }

    public String getName() {
        return name;
    }

    public Location getLocation() {
        return location;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString(){
        return "Place{"+"name='"+name+'\''+",location="+location+",address='"+address+'\''+'}';
    }

    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Place place=(Place) o;
        return Objects.equals(name,place.name)&&
                Objects.equals(location,place.location) &&
                Objects.equals(address,place.address);
    }

    @Override
    public int hashCode(){
        return Objects.hash(name,location,address);
    }
}
