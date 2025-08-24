package com.makers.floris.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "airports")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Airport {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "icao_code", length = 4)
    private String icaoCode;

    @Column(name = "iata_code", length = 3)
    private String iataCode;

    @Column(name = "name", length = 50)
    private String name;

    @Column(name = "city", length = 50)
    private String city;

    @Column(name = "country", length = 50)
    private String country;

    @Column(name = "lat_deg")
    private Integer latDeg;

    @Column(name = "lat_min")
    private Integer latMin;

    @Column(name = "lat_sec")
    private Integer latSec;

    @Column(name = "lat_dir", length = 1)
    private String latDir;

    @Column(name = "lon_deg")
    private Integer lonDeg;

    @Column(name = "lon_min")
    private Integer lonMin;

    @Column(name = "lon_sec")
    private Integer lonSec;

    @Column(name = "lon_dir", length = 1)
    private String lonDir;

    @Column(name = "altitude")
    private Integer altitude;

    @Column(name = "lat_decimal")
    private Double latDecimal;

    @Column(name = "lon_decimal")
    private Double lonDecimal;
}
