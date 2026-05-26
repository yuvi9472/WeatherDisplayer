package com.weatherdisplayer.app.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.beans.factory.annotation.Value;

import com.weatherdisplayer.app.dto.WeatherResponse;

@Service
public class WeatherService {
    
    @Autowired
    private RestTemplate restTemplate;

    @Value("${weather.api.key}")
    private String apikey;

    public WeatherResponse getWeather(String city){

        String url = "https://weather.visualcrossing.com/VisualCrossingWebServices/rest/services/timeline/"
            + city
            + "?unitGroup=us&key="
            + apikey
            + "&contentType=json";

        WeatherResponse response = restTemplate.getForObject(url, WeatherResponse.class);

        return response;
    }
}
