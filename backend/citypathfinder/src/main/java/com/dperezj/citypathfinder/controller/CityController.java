package com.dperezj.citypathfinder.controller;
import com.dperezj.citypathfinder.model.City;
import com.dperezj.citypathfinder.repository.CityRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cities")
@CrossOrigin(origins = "http://localhost:5173")
public class CityController {
    private final CityRepository cityRepository;
    public CityController(CityRepository cityRepository) {
        this.cityRepository = cityRepository;
    }

    @GetMapping
    public List<City> getAllCities() {
        return cityRepository.findAll();
    }
}
