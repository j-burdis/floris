package com.makers.floris.controller;

import com.makers.floris.model.AirportWeatherForecast;
import com.makers.floris.service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class WeatherController {

    @Autowired
    private WeatherService weatherService;

    @GetMapping("/")
    public String landingPage() {
        return "Weather forecast";
    }

    @GetMapping("/average-weather/{cityName}")
    public String averageWeather(@PathVariable String cityName, Model model) {
        try {
            AirportWeatherForecast forecast = weatherService.createWeatherForecast(cityName);

            model.addAttribute("cityName", forecast.getCityName());
            model.addAttribute("airportName", forecast.getAirportName());
            model.addAttribute("startDate", forecast.getStartDate());
            model.addAttribute("endDate", forecast.getEndDate());
            model.addAttribute("averageTemperature", String.format("%.1f°C", forecast.getAverageTemperature()));
            model.addAttribute("forecastId", forecast.getId());
            model.addAttribute("success", "Weather forecast saved to database with ID: " + forecast.getId());

        } catch (Exception e) {
            model.addAttribute("error", "Error processing weather data: " + e.getMessage());
        }

        return "AverageWeather";
    }
}

//    @GetMapping("/average-weather")
//    public String averageWeather(Model model) {
//        String apiUrl = "https://api.open-meteo.com/v1/forecast?latitude=55.00&longitude=-1.74&hourly=temperature_2m,weather_code";
//        RestTemplate restTemplate = new RestTemplate();
//        String weatherData = restTemplate.getForObject(apiUrl, String.class);
//
//        model.addAttribute("weatherData", weatherData);
//
//        return "AverageWeather";
//    }