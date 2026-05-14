package com.dperezj.citypathfinder.controller;

import com.dperezj.citypathfinder.model.City;
import com.dperezj.citypathfinder.repository.CityRepository;
import com.dperezj.citypathfinder.service.RouteService;
import org.springframework.web.bind.annotation.*;


@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/route")
public class RouteController {
    private final RouteService routeService;
    private CityRepository cityRepository;
    public RouteController(RouteService routeService, CityRepository cityRepository) {
        this.routeService = routeService;
        this.cityRepository = cityRepository;
    }

    @GetMapping("/shortest")
    public String getRoute(@RequestParam String start, @RequestParam String end) {
        City origin = cityRepository.findByCity(start);
        City destination = cityRepository.findByCity(end);
        String path = routeService.showPath(origin,destination).toString();
        String dist_mi = routeService.getDistance(origin,destination).toString();
        return "path: "+path+" distance: "+dist_mi+" miles";
    }

}
