package com.dperezj.citypathfinder.controller;
import com.dperezj.citypathfinder.graph.RoadGraph;
import com.dperezj.citypathfinder.model.Road;
import com.dperezj.citypathfinder.repository.RoadRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/roads")
@CrossOrigin(origins = "http://localhost:5173")
public class RoadController {
    private final RoadRepository roadRepository;

    private List<Road> roads;
    public RoadController(RoadRepository roadRepository) {
        this.roadRepository = roadRepository;
        roads = this.roadRepository.findAll();


    }
    @GetMapping
    public List<Road> getAllRoads() {
        return this.roadRepository.findAll();
    }
}
