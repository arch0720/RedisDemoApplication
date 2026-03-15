package com.example.redis.RedisDemoApplication.repository;

import com.example.redis.RedisDemoApplication.entity.Weather;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface WeatherRepository extends JpaRepository<Weather,Integer> {
    Optional<Weather> findByCity(String city);
}
