package com.weatherdisplayer.app.dto;

import java.util.List;

public class WeatherResponse {
    
    private String resolvedAddress;

    private List<WeatherData>days;

    public String getResolvedAddress() {
        return resolvedAddress;
    }

    public void setResolvedAddress(String resolvedAddress) {
        this.resolvedAddress = resolvedAddress;
    }

    public List<WeatherData> getDays() {
        return days;
    }

    public void setDays(List<WeatherData> days) {
        this.days = days;
    }
    
}
