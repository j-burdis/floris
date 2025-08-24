package com.makers.floris.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.makers.floris.model.Airport;
import com.makers.floris.model.AirportWeatherForecast;
import com.makers.floris.repository.AirportRepository;
import com.makers.floris.repository.AirportWeatherForecastRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

@Service
public class WeatherService {

    private final ObjectMapper objectMapper = new ObjectMapper();
    private final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    @Autowired
    private AirportRepository airportRepository;

    @Autowired
    private AirportWeatherForecastRepository forecastRepository;

    public AirportWeatherForecast createWeatherForecast(String cityName) throws Exception {
        LocalDate startDate = LocalDate.now();
        LocalDate endDate = startDate.plusDays(6);

        String startDateStr = startDate.format(dateFormatter);
        String endDateStr = endDate.format(dateFormatter);

        Airport airport = findAirportByCity(cityName);
        if (airport == null) {
            throw new RuntimeException("No airport found for city: " + cityName);
        }

        if (airport.getLatDecimal() == null || airport.getLonDecimal() == null ||
                airport.getLatDecimal() == 0.0 || airport.getLonDecimal() == 0.0) {
            throw new RuntimeException("Invalid coordinates for airport in " + cityName);
        }

        String apiUrl = String.format(
                "https://api.open-meteo.com/v1/forecast?latitude=%s&longitude=%s&daily=temperature_2m_mean&timezone=auto&forecast_days=7",
                airport.getLatDecimal(),
                airport.getLonDecimal()
        );

        RestTemplate restTemplate = new RestTemplate();
        String weatherData = restTemplate.getForObject(apiUrl, String.class);

        JsonNode weatherJson = objectMapper.readTree(weatherData);
        JsonNode dailyTemps = weatherJson.get("daily").get("temperature_2m_mean");

        double totalTemp = 0;
        int count = 0;

        for (JsonNode temp : dailyTemps) {
            if (!temp.isNull()) {
                totalTemp += temp.asDouble();
                count++;
            }
        }

        double averageTemp = count > 0 ? totalTemp / count : 0;

        AirportWeatherForecast forecast = new AirportWeatherForecast();
        forecast.setCityName(airport.getCity());
        forecast.setAirportName(airport.getName());
        forecast.setStartDate(startDateStr);
        forecast.setEndDate(endDateStr);
        forecast.setAverageTemperature(Math.round(averageTemp * 10.0) / 10.0); // Round to 1 decimal place

        return forecastRepository.save(forecast);
    }

    private Airport findAirportByCity(String cityName) {

        List<Airport> airports = airportRepository.findByCityWithValidCoordinates(cityName);

        if (!airports.isEmpty()) {
            return airports.get(0);
        }

        return null;
    }
}
