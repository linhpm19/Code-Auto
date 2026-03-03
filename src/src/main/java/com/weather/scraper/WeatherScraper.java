package com.weather.scraper;

import com.weather.model.WeatherData;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
import java.time.LocalDate;

public class WeatherScraper {
    public static WeatherData getWeather(String city) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try {
            driver.get("https://www.accuweather.com/");
            WebElement search = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("input.search-input")));
            search.sendKeys(city);
            search.sendKeys(Keys.ENTER);
            WebElement result = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("div.locations-list a")));
            result.click();
            String temp = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.display-temp"))).getText();
            String condition = driver.findElement(By.cssSelector("div.current-weather div.phrase")).getText();
            return new WeatherData(LocalDate.now().toString(), city, temp, condition);
        } finally {
            driver.quit();
        }
    }
}