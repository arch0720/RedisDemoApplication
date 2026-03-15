package com.example.redis.RedisDemoApplication.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Weather {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String city;
    private String forecast;
}

