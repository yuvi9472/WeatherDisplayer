package com.weatherdisplayer.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.weatherdisplayer.app.dto.WeatherResponse;
import com.weatherdisplayer.app.service.WeatherService;


@RestController
public class WeatherController {
    
    @Autowired
    private WeatherService weatherService;

    @GetMapping("/weather")
    public WeatherResponse getWeather(@RequestParam String city) {
        
        return weatherService.getWeather(city);
    }
    
}
