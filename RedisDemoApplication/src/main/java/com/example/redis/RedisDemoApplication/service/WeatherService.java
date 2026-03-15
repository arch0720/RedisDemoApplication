package com.example.redis.RedisDemoApplication.service;

import com.example.redis.RedisDemoApplication.entity.Weather;

import java.util.List;

public interface WeatherService {
    Weather saveWeather(Weather weather);
    String getWeatherByCity(String city);
    List<Weather> getAllWeather();

    Weather updateWeather(Integer id, Weather weather);

    void deleteWeather(Integer id);
}
