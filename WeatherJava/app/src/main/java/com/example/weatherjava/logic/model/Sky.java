package com.example.weatherjava.logic.model;

public class Sky {
   private final String info;
    private final int icon;
    private final int bg;


    public Sky(String info,int icon,int bg) {
        this.info = info;
        this.icon=icon;
        this.bg=bg;
    }
    public String getInfo() {
        return info;
    }

    public int getIcon() {
        return icon;
    }

    public int getBg() {
        return bg;
    }


}
