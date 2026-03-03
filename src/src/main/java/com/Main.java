package com;

import com.weather.model.WeatherData;
import com.weather.scraper.WeatherScraper;
import com.weather.sheets.*;

public class Main {
    public static void main(String[] args) throws Exception {
        WeatherData data = WeatherScraper.getWeather("Hanoi");
        GoogleSheetWriter.write(GoogleSheetService.getService(), data);
        System.out.println("DONE");
    }
}