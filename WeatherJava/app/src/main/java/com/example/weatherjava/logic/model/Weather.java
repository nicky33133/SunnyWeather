package com.example.weatherjava.logic.model;

import java.util.Objects;

public class Weather {
    private RealtimeResponse.Realtime realtime;
    private DailyResponse.Daily daily;


    public Weather() {
    }

    public Weather(RealtimeResponse.Realtime realtime, DailyResponse.Daily daily) {
        this.realtime = realtime;
        this.daily = daily;
    }

    public RealtimeResponse.Realtime getRealtime() {
        return realtime;
    }

    public void setRealtime(RealtimeResponse.Realtime realtime) {
        this.realtime = realtime;
    }

    public DailyResponse.Daily getDaily() {
        return daily;
    }

    public void setDaily(DailyResponse.Daily daily) {
        this.daily = daily;
    }

    // equals、hashCode、toString（data class 的标配）
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Weather weather = (Weather) o;
        return Objects.equals(realtime, weather.realtime) &&
                Objects.equals(daily, weather.daily);
    }

    @Override
    public int hashCode() {
        return Objects.hash(realtime, daily);
    }

    @Override
    public String toString() {
        return "Weather{" +
                "realtime=" + realtime +
                ", daily=" + daily +
                '}';
    }
}
