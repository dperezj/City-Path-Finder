package com.dperezj.citypathfinder.repository;

import com.dperezj.citypathfinder.model.Road;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RoadRepository extends JpaRepository<Road, Integer> {
    List<Road> findByOrigin(String origin);
    Road findByOriginAndDestination(String origin, String destination);

}