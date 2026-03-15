package com.example.redis.RedisDemoApplication.service;

import com.example.redis.RedisDemoApplication.entity.Weather;
import com.example.redis.RedisDemoApplication.repository.WeatherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class WeatherServiceImpl implements WeatherService {
    @Autowired
    private WeatherRepository weatherRepository;

    @Override
    public Weather saveWeather(Weather weather) {
        return weatherRepository.save(weather);
    }

    @Override
    @Cacheable(cacheNames="weather")
    public String getWeatherByCity(String city) {
         Optional<Weather> weather= weatherRepository.findByCity(city);
         return  weather.map(Weather::getForecast).orElseThrow(()->new RuntimeException("Weather not found"));
    }

    @Override
    public List<Weather> getAllWeather() {
        return weatherRepository.findAll();
    }

    @Override
    @CachePut(cacheNames = "weather", key ="#weather.city")
    public Weather updateWeather(Integer id, Weather weather) {

        Weather existing = weatherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Weather not found with id: " + id));

        existing.setCity(weather.getCity());
        existing.setForecast(weather.getForecast());

        return weatherRepository.save(existing);
    }

    @Override
    public void deleteWeather(Integer id) {
        if (!weatherRepository.existsById(id)) {
            throw new RuntimeException("Weather not found with id: " + id);
        }
        weatherRepository.deleteById(id);
    }

}
