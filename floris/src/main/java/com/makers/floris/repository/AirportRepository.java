package com.makers.floris.repository;

import com.makers.floris.model.Airport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AirportRepository extends JpaRepository<Airport, Long> {
    List<Airport> findByCityIgnoreCase(String city);

    @Query("SELECT a FROM Airport a WHERE UPPER(a.city) = UPPER(:city) " +
            "AND a.latDecimal IS NOT NULL AND a.lonDecimal IS NOT NULL " +
            "ORDER BY a.name ASC")

    List<Airport> findByCityWithValidCoordinates(@Param("city") String city);

//    Airport findByIataCodeIgnoreCase(String iataCode);

//    Airport findByIcaoCodeIgnoreCase(String icaoCode);
}

