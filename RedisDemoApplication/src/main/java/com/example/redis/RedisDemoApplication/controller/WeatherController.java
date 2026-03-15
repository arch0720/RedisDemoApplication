package com.example.redis.RedisDemoApplication.controller;

import com.example.redis.RedisDemoApplication.entity.Weather;
import com.example.redis.RedisDemoApplication.service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/weather")
public class WeatherController {

    @Autowired
    private WeatherService weatherService;


    @PostMapping
    public Weather create(@RequestBody Weather weather) {
        return weatherService.saveWeather(weather);
    }

    @GetMapping
    public String getByCity(@RequestParam String city) {
        return weatherService.getWeatherByCity(city);
    }


    @GetMapping("/all")
    public List<Weather> getAll() {
        return weatherService.getAllWeather();
    }

    @PutMapping("/{id}")
    public Weather update(@PathVariable Integer id, @RequestBody Weather weather) {
        return weatherService.updateWeather(id, weather);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Integer id) {
        weatherService.deleteWeather(id);
        return "Weather deleted successfully";
    }

}
