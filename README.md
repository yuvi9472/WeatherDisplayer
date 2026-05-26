# Weather App

A simple Spring Boot weather application that fetches real-time weather data using an external weather API.

## Features

- Fetch current weather by city name
- REST API built with Spring Boot
- JSON response handling
- External API integration
- Simple controller-based architecture

## Technologies Used

- Java
- Spring Boot
- Maven
- REST APIs
- JSON

## Project Structure

src
├── controller
├── service
├── model
└── resources

## API Endpoint

GET /weather?city=CityName

Example:

http://localhost:8080/weather?city=Delhi

## Important

Add your own API key in `src/main/resources/application.properties` before running the application.

You can get a free API key from :https://www.visualcrossing.com/