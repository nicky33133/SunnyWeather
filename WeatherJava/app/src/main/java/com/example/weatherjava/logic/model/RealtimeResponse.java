package com.example.weatherjava.logic.model;

import com.google.gson.annotations.SerializedName;

import java.util.Objects;

public class RealtimeResponse {

    private String status;
    private Result result;

    public RealtimeResponse(){}

    public RealtimeResponse(String status,Result result){
        this.status=status;
        this.result=result;
    }
    public String getStatus(){
        return status;
    }

    public Result getResult() {
        return result;
    }

    public void setResult(Result result) {
        this.result = result;
    }

    @Override
    public boolean equals(Object o){
        if (this==o)return true;
        if (o==null|| getClass()!=o.getClass() ) return false;
        RealtimeResponse that=(RealtimeResponse) o;
        return Objects.equals(status,that.status) && Objects.equals(result,that.result);
    }

    @Override
    public int hashCode(){
        return Objects.hash(status,result);
    }

    @Override
    public String toString(){
        return "RealtimeResponse{" +
                "status='" + status + '\'' +
                ", result=" + result +
                '}';
    }


    public static class Result{
        private Realtime realtime;

        public Result(){}

        public Result(Realtime realtime){
            this.realtime=realtime;
        }
        public Realtime getRealtime(){
            return realtime;
        }

        public void setRealtime(Realtime realtime) {
            this.realtime = realtime;
        }

        @Override
        public boolean equals(Object o){
            if (this==o)return true;
            if (o==null || getClass()  != o.getClass()) return false;
            Result result=(Result) o;
            return Objects.equals(realtime,result.realtime);
        }

        @Override
        public int hashCode(){
            return Objects.hash(realtime);
        }

        @Override
        public String toString(){
            return  "Result{" +
                    "realtime=" + realtime +
                    '}';
        }
    }


    public static class Realtime{
        private String skycon;
        private float temperature;
        @SerializedName("air_quality")
        private AirQuality airQuality;

        public Realtime(){}

        public Realtime(String skycon,float temperature,AirQuality airQuality){
            this.skycon=skycon;
            this.temperature=temperature;
            this.airQuality=airQuality;
        }
        public String getSkycon(){
            return skycon;
        }

        public void setSkycon(String skycon) {
            this.skycon = skycon;
        }

        public float getTemperature() {
            return temperature;
        }

        public void setTemperature(float temperature) {
            this.temperature = temperature;
        }

        public AirQuality getAirQuality() {
            return airQuality;
        }

        public void setAirQuality(AirQuality airQuality) {
            this.airQuality = airQuality;
        }

        @Override
        public boolean equals(Object o){
            if (this==o)return true;
            if (o==null||getClass()!=o.getClass() ) return false;
            Realtime realtime=(Realtime) o;
            return Float.compare(realtime.temperature,temperature)==0&&Objects.equals(skycon,realtime.skycon)&&Objects.equals(airQuality,realtime.airQuality);
        }

        @Override
        public int hashCode(){
            return Objects.hash(skycon,temperature,airQuality);
        }

        @Override
        public String toString(){
            return "Realtime{" +
                    "skycon='" + skycon + '\'' +
                    ", temperature=" + temperature +
                    ", airQuality=" + airQuality +
                    '}';
        }

    }
    public static class AirQuality{
        private AQI aqi;
        public AirQuality(){}

        public AirQuality(AQI aqi){
            this.aqi=aqi;
        }

        public AQI getAqi() {
            return aqi;
        }

        public void setAqi(AQI aqi) {
            this.aqi = aqi;
        }
        @Override
        public boolean equals(Object o){
            if (this==o)return true;
            if (o==null||getClass() != o.getClass())return false;
            AirQuality that=(AirQuality) o;
            return Objects.equals(aqi,that.aqi);
        }

        @Override
        public int hashCode(){
            return Objects.hash(aqi);
        }
        @Override
        public String toString(){
            return "AirQuality{" +
                    "aqi=" + aqi +
                    '}';
        }

    }

    public static class AQI{
        private float chn;
        public AQI(){}
        public AQI(float chn){
            this.chn=chn;
        }

        public float getChn() {
            return chn;
        }

        public void setChn(float chn) {
            this.chn = chn;
        }

        @Override
        public boolean equals(Object o){
            if (this==o)return true;
            if (o==null||getClass()!=o.getClass())return false;
            AQI aqi=(AQI) o;
            return Float.compare(aqi.chn,chn)==0;
        }
        @Override
        public int hashCode(){
            return Objects.hash(chn);
        }
        @Override
        public String toString(){
            return "AQI{" +
                    "chn=" + chn +
                    '}';
        }
    }

}
