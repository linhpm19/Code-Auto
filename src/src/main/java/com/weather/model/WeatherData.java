package com.weather.model;

public class WeatherData {
    public String date;
    public String city;
    public String temperature;
    public String condition;

    public WeatherData(String date, String city, String temperature, String condition) {
        this.date = date;
        this.city = city;
        this.temperature = temperature;
        this.condition = condition;
    }
}