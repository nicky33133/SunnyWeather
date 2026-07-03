package com.example.weatherjava.logic.model;

import com.google.gson.annotations.SerializedName;

import java.util.Date;
import java.util.List;
import java.util.Objects;

public class DailyResponse {

    private String status;
    private Result result;

    public DailyResponse(){}

    public DailyResponse(String status,Result result){
        this.status=status;
        this.result=result;
    }
    public String getStatus(){
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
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
        if (o==null||getClass()!=o.getClass())return false;
        DailyResponse that=(DailyResponse) o;
        return Objects.equals(status,that.status)&&Objects.equals(result,that.result);
    }
    @Override
    public String toString(){
        return  "DailyResponse{" +
                "status='" + status + '\'' +
                ", result=" + result +
                '}';
    }


    public static class Result{
        private Daily daily;
        public Result(){}
        public Result(Daily daily){
            this.daily=daily;
        }

        public Daily getDaily() {
            return daily;
        }

        public void setDaily(Daily daily) {
            this.daily = daily;
        }
        @Override
        public boolean equals(Object o){
            if (this==o)return true;
            if (o==null|| getClass()!=o.getClass())return false;
            Result result=(Result)o;
            return Objects.equals(daily,result.daily);
        }

        @Override
        public int hashCode(){
            return Objects.hash(daily);
        }
        @Override
        public String toString() {
            return "Result{" +
                    "daily=" + daily +
                    '}';
        }
    }


    public static class Daily {
        private List<Temperature> temperature;
        private List<Skycon> skycon;

        @SerializedName("life_index")
        private LifeIndex lifeIndex;

        public Daily() {
        }

        public Daily(List<Temperature> temperature, List<Skycon> skycon, LifeIndex lifeIndex) {
            this.temperature = temperature;
            this.skycon = skycon;
            this.lifeIndex = lifeIndex;
        }

        public List<Temperature> getTemperature() {
            return temperature;
        }

        public void setTemperature(List<Temperature> temperature) {
            this.temperature = temperature;
        }

        public List<Skycon> getSkycon() {
            return skycon;
        }

        public void setSkycon(List<Skycon> skycon) {
            this.skycon = skycon;
        }

        public LifeIndex getLifeIndex() {
            return lifeIndex;
        }

        public void setLifeIndex(LifeIndex lifeIndex) {
            this.lifeIndex = lifeIndex;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Daily daily = (Daily) o;
            return Objects.equals(temperature, daily.temperature) &&
                    Objects.equals(skycon, daily.skycon) &&
                    Objects.equals(lifeIndex, daily.lifeIndex);
        }

        @Override
        public int hashCode() {
            return Objects.hash(temperature, skycon, lifeIndex);
        }

        @Override
        public String toString() {
            return "Daily{" +
                    "temperature=" + temperature +
                    ", skycon=" + skycon +
                    ", lifeIndex=" + lifeIndex +
                    '}';
        }
    }

    public static class Temperature {
        private float max;
        private float min;

        public Temperature() {
        }

        public Temperature(float max, float min) {
            this.max = max;
            this.min = min;
        }

        public float getMax() {
            return max;
        }

        public void setMax(float max) {
            this.max = max;
        }

        public float getMin() {
            return min;
        }

        public void setMin(float min) {
            this.min = min;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Temperature that = (Temperature) o;
            return Float.compare(that.max, max) == 0 &&
                    Float.compare(that.min, min) == 0;
        }

        @Override
        public int hashCode() {
            return Objects.hash(max, min);
        }

        @Override
        public String toString() {
            return "Temperature{" +
                    "max=" + max +
                    ", min=" + min +
                    '}';
        }
    }


    public static class Skycon {
        private String value;
        private Date date;   // java.util.Date

        public Skycon() {
        }

        public Skycon(String value, Date date) {
            this.value = value;
            this.date = date;
        }

        public String getValue() {
            return value;
        }

        public void setValue(String value) {
            this.value = value;
        }

        public Date getDate() {
            return date;
        }

        public void setDate(Date date) {
            this.date = date;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Skycon skycon = (Skycon) o;
            return Objects.equals(value, skycon.value) &&
                    Objects.equals(date, skycon.date);
        }

        @Override
        public int hashCode() {
            return Objects.hash(value, date);
        }

        @Override
        public String toString() {
            return "Skycon{" +
                    "value='" + value + '\'' +
                    ", date=" + date +
                    '}';
        }
    }

    public static class LifeIndex {
        private List<LifeDescription> coldRisk;
        private List<LifeDescription> carWashing;
        private List<LifeDescription> ultraviolet;
        private List<LifeDescription> dressing;

        public LifeIndex() {
        }

        public LifeIndex(List<LifeDescription> coldRisk, List<LifeDescription> carWashing,
                         List<LifeDescription> ultraviolet, List<LifeDescription> dressing) {
            this.coldRisk = coldRisk;
            this.carWashing = carWashing;
            this.ultraviolet = ultraviolet;
            this.dressing = dressing;
        }

        public List<LifeDescription> getColdRisk() {
            return coldRisk;
        }

        public void setColdRisk(List<LifeDescription> coldRisk) {
            this.coldRisk = coldRisk;
        }

        public List<LifeDescription> getCarWashing() {
            return carWashing;
        }

        public void setCarWashing(List<LifeDescription> carWashing) {
            this.carWashing = carWashing;
        }

        public List<LifeDescription> getUltraviolet() {
            return ultraviolet;
        }

        public void setUltraviolet(List<LifeDescription> ultraviolet) {
            this.ultraviolet = ultraviolet;
        }

        public List<LifeDescription> getDressing() {
            return dressing;
        }

        public void setDressing(List<LifeDescription> dressing) {
            this.dressing = dressing;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            LifeIndex lifeIndex = (LifeIndex) o;
            return Objects.equals(coldRisk, lifeIndex.coldRisk) &&
                    Objects.equals(carWashing, lifeIndex.carWashing) &&
                    Objects.equals(ultraviolet, lifeIndex.ultraviolet) &&
                    Objects.equals(dressing, lifeIndex.dressing);
        }

        @Override
        public int hashCode() {
            return Objects.hash(coldRisk, carWashing, ultraviolet, dressing);
        }

        @Override
        public String toString() {
            return "LifeIndex{" +
                    "coldRisk=" + coldRisk +
                    ", carWashing=" + carWashing +
                    ", ultraviolet=" + ultraviolet +
                    ", dressing=" + dressing +
                    '}';
        }
    }


    public static class LifeDescription {
        private String desc;

        public LifeDescription() {
        }

        public LifeDescription(String desc) {
            this.desc = desc;
        }

        public String getDesc() {
            return desc;
        }

        public void setDesc(String desc) {
            this.desc = desc;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            LifeDescription that = (LifeDescription) o;
            return Objects.equals(desc, that.desc);
        }

        @Override
        public int hashCode() {
            return Objects.hash(desc);
        }

        @Override
        public String toString() {
            return "LifeDescription{" +
                    "desc='" + desc + '\'' +
                    '}';
        }
    }



}
