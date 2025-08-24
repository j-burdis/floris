
//    below is from db extraction section

//    @GetMapping("/average-weather/{cityName}")
//    public String averageWeather(@PathVariable String cityName, Model model) {
//        try {
//            Airport airport = findAirportByCity(cityName);
//            if (airport == null) {
//                model.addAttribute("error", "No airport found for city: " + cityName);
//                return "AverageWeather";
//            }
//
//            if (airport.getLatDecimal() == null || airport.getLonDecimal() == null ||
//                    airport.getLatDecimal() == 0.0 || airport.getLonDecimal() == 0.0) {
//                model.addAttribute("error", "Invalid coordinates for airport in " + cityName);
//                return "AverageWeather";
//            }
//
//            String apiUrl = String.format(
//                    "https://api.open-meteo.com/v1/forecast?latitude=%s&longitude=%s&daily=temperature_2m_mean&timezone=auto&forecast_days=7",
//                    airport.getLatDecimal(),
//                    airport.getLonDecimal()
//            );
//
//            RestTemplate restTemplate = new RestTemplate();
//            String weatherData = restTemplate.getForObject(apiUrl, String.class);
//
//            JsonNode weatherJson = objectMapper.readTree(weatherData);
//            JsonNode dailyTemps = weatherJson.get("daily").get("temperature_2m_mean");
//
//            double totalTemp = 0;
//            int count = 0;
//
//            for (JsonNode temp : dailyTemps) {
//                if (!temp.isNull()) {
//                    totalTemp += temp.asDouble();
//                    count++;
//                }
//            }
//
//            double averageTemp = count > 0 ? totalTemp / count : 0;
//
//            model.addAttribute("cityName", airport.getCity());
//            model.addAttribute("airportName", airport.getName());
//            model.addAttribute("airportCode", airport.getIataCode() != null ? airport.getIataCode() : airport.getIcaoCode());
//            model.addAttribute("averageTemperature", String.format("%.1f°C", averageTemp));
//            model.addAttribute("weatherData", weatherData);
//
//        } catch (Exception e) {
//            model.addAttribute("error", "Error fetching weather data: " + e.getMessage());
//        }
//
//        return "AverageWeather";
//    }

//    private Airport findAirportByCity(String cityName) {
//        // First try to find airports with valid coordinates for the city
//        List<Airport> airports = airportRepository.findByCityWithValidCoordinates(cityName);
//
//        if (!airports.isEmpty()) {
//            // Return the first airport (they're ordered by name)
//            return airports.get(0);
//        }
//
//        // Fallback: try to find any airport for the city
//        List<Airport> allAirports = airportRepository.findByCityIgnoreCase(cityName);
//
//        // Filter for airports with valid coordinates
//        for (Airport airport : allAirports) {
//            if (airport.getLatDecimal() != null && airport.getLonDecimal() != null &&
//                    airport.getLatDecimal() != 0.0 && airport.getLonDecimal() != 0.0) {
//                return airport;
//            }
//        }
//
//        return null;
//    }

//    below is from uk-cities.json file

//    @GetMapping("/average-weather/{cityName}")
//    public String averageWeather(@PathVariable String cityName, Model model) {
//        try {
//            City city = findCityByName(cityName);
//            if (city == null) {
//                model.addAttribute("error", "City not found: " + cityName);
//                return "AverageWeather";
//            }
//
//            String apiUrl = String.format(
//                    "https://api.open-meteo.com/v1/forecast?latitude=%s&longitude=%s&daily=temperature_2m_mean&timezone=Europe/London&forecast_days=7",
//                    city.getLat(),
//                    city.getLng()
//            );
//
//            RestTemplate restTemplate = new RestTemplate();
//            String weatherData = restTemplate.getForObject(apiUrl, String.class);
//
//            JsonNode weatherJson = objectMapper.readTree(weatherData);
//            JsonNode dailyTemps = weatherJson.get("daily").get("temperature_2m_mean");
//
//            double totalTemp = 0;
//            int count = 0;
//
//            for (JsonNode temp : dailyTemps) {
//                if (!temp.isNull()) {
//                    totalTemp += temp.asDouble();
//                    count++;
//                }
//            }
//
//            double averageTemp = count > 0 ? totalTemp / count : 0;
//
//            model.addAttribute("cityName", city.getCity());
//            model.addAttribute("averageTemperature", String.format("%.1f°C", averageTemp));
//            model.addAttribute("weatherData", weatherData);
//
//        } catch (Exception e) {
//            model.addAttribute("error", "Error fetching weather data: " + e.getMessage());
//        }
//
//        return "AverageWeather";
//    }
//
//    private City findCityByName(String cityName) throws IOException {
//        ClassPathResource resource = new ClassPathResource("static/uk-cities.json");
//        InputStream inputStream = resource.getInputStream();
//
//        JsonNode citiesJson = objectMapper.readTree(inputStream);
//
//        for (JsonNode cityNode : citiesJson) {
//            String name = cityNode.get("city").asText();
//            if (name.equalsIgnoreCase(cityName)) {
//                City city = new City();
//                city.setCity(name);
//                city.setLat(cityNode.get("lat").asText());
//                city.setLng(cityNode.get("lng").asText());
//                city.setCountry(cityNode.get("country").asText());
//                return city;
//            }
//        }
//
//        return null;
//    }
//
//    public static class City {
//        private String city;
//        private String lat;
//        private String lng;
//        private String country;
//
//        public String getCity() { return city; }
//        public void setCity(String city) { this.city = city; }
//
//        public String getLat() { return lat; }
//        public void setLat(String lat) { this.lat = lat; }
//
//        public String getLng() { return lng; }
//        public void setLng(String lng) { this.lng = lng; }
//
//        public String getCountry() { return country; }
//        public void setCountry(String country) { this.country = country; }
//    }
