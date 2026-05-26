package com.weatherdisplayer.app.dto;

public class WeatherData {
    private double tempmin;
    private double temp;
    private double feelslike;
    private double humidity;
    private double precip;
    private double precipprob;
    private double windgust;
    private double windspeed;
    private double winddir;
    private double cloudcover;
    private double visibility;
    private double solarenergy;

    private int uvindex;
    private int severerisk;

    private String sunrise;
    private String sunset;
    
    public double getTempmin() {
        return tempmin;
    }
    
    public void setTempmin(double tempmin) {
        this.tempmin = tempmin;
    }
    
    public double getTemp() {
        return temp;
    }
    
    public void setTemp(double temp) {
        this.temp = temp;
    }
    
    public double getFeelslike() {
        return feelslike;
    }
    
    public void setFeelslike(double feelslike) {
        this.feelslike = feelslike;
    }
    
    public double getHumidity() {
        return humidity;
    }
    
    public void setHumidity(double humidity) {
        this.humidity = humidity;
    }
    
    public double getPrecip() {
        return precip;
    }
    
    public void setPrecip(double precip) {
        this.precip = precip;
    }
    
    public double getPrecipprob() {
        return precipprob;
    }

    public void setPrecipprob(double precipprob) {
        this.precipprob = precipprob;
    }
    
    public double getWindgust() {
        return windgust;
    }
    
    public void setWindgust(double windgust) {
        this.windgust = windgust;
    }
    
    public double getWindspeed() {
        return windspeed;
    }
    
    public void setWindspeed(double windspeed) {
        this.windspeed = windspeed;
    }
    
    public double getWinddir() {
        return winddir;
    }
    
    public void setWinddir(double winddir) {
        this.winddir = winddir;
    }
    
    public double getCloudcover() {
        return cloudcover;
    }
    
    public void setCloudcover(double cloudcover) {
        this.cloudcover = cloudcover;
    }
    
    public double getVisibility() {
        return visibility;
    }
    
    public void setVisibility(double visibility) {
        this.visibility = visibility;
    }
    
    public double getSolarenergy() {
        return solarenergy;
    }
    
    public void setSolarenergy(double solarenergy) {
        this.solarenergy = solarenergy;
    }
    
    public int getUvindex() {
        return uvindex;
    }
    
    public void setUvindex(int uvindex) {
        this.uvindex = uvindex;
    }
    
    public int getSevererisk() {
        return severerisk;
    }
    
    public void setSevererisk(int severerisk) {
        this.severerisk = severerisk;
    }
    
    public String getSunrise() {
        return sunrise;
    }
    
    public void setSunrise(String sunrise) {
        this.sunrise = sunrise;
    }
    
    public String getSunset() {
        return sunset;
    }
    
    public void setSunset(String sunset) {
        this.sunset = sunset;
    }
    
}
