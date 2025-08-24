CREATE TABLE airport_weather_forecast (
    id SERIAL PRIMARY KEY,
    city_name VARCHAR(100) NOT NULL,
    airport_name VARCHAR(100) NOT NULL,
    start_date VARCHAR(100) NOT NULL,
    end_date VARCHAR(100) NOT NULL,
    average_temperature DECIMAL(5,2) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);