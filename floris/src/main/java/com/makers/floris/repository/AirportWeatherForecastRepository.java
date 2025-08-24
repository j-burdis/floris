package com.makers.floris.repository;

import com.makers.floris.model.AirportWeatherForecast;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AirportWeatherForecastRepository extends JpaRepository<AirportWeatherForecast, Long> {

    List<AirportWeatherForecast> findByCityNameIgnoreCase(String cityName);

}
