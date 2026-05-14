package com.dperezj.citypathfinder.repository;

import com.dperezj.citypathfinder.model.City;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CityRepository extends JpaRepository<City, Integer> {
    City findByCity(String city);
}
