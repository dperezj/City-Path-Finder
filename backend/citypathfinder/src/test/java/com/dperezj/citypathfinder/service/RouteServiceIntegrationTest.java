package com.dperezj.citypathfinder.service;

import com.dperezj.citypathfinder.model.City;
import com.dperezj.citypathfinder.repository.CityRepository;
import com.dperezj.citypathfinder.repository.RoadRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class RouteServiceIntegrationTest {

    @Autowired
    private RouteService routeService;

    @Autowired
    private CityRepository cityRepository;

    @Autowired
    private RoadRepository roadRepository;

    @Test
    void database_shouldContainImportantCities() {
        assertNotNull(cityRepository.findByCity("Seattle"));
        assertNotNull(cityRepository.findByCity("Tacoma"));
        assertNotNull(cityRepository.findByCity("Olympia"));
        assertNotNull(cityRepository.findByCity("Portland"));
        assertNotNull(cityRepository.findByCity("Ellensburg"));
        assertNotNull(cityRepository.findByCity("Spokane"));
        assertNotNull(cityRepository.findByCity("Salt Lake City"));
        assertNotNull(cityRepository.findByCity("Denver"));
    }

    @Test
    void database_shouldContainImportantRoads() {
        assertNotNull(roadRepository.findByOriginAndDestination("Seattle", "Tacoma"));
        assertNotNull(roadRepository.findByOriginAndDestination("Tacoma", "Olympia"));
        assertNotNull(roadRepository.findByOriginAndDestination("Olympia", "Portland"));
        assertNotNull(roadRepository.findByOriginAndDestination("Seattle", "Ellensburg"));
        assertNotNull(roadRepository.findByOriginAndDestination("Ellensburg", "Spokane"));
    }

    @Test
    void showPath_shouldReturnShortestPathFromSeattleToPortland() {
        City seattle = cityRepository.findByCity("Seattle");
        City portland = cityRepository.findByCity("Portland");

        List<String> path = routeService.showPath(seattle, portland);

        assertEquals(
                List.of("Seattle", "Tacoma", "Olympia", "Portland"),
                path
        );
    }

    @Test
    void getDistance_shouldReturnShortestDistanceFromSeattleToPortland() {
        City seattle = cityRepository.findByCity("Seattle");
        City portland = cityRepository.findByCity("Portland");

        Double distance = routeService.getDistance(seattle, portland);

        assertEquals(156.8, distance, 0.001);
    }

    @Test
    void showPath_shouldReturnShortestPathFromSeattleToSpokane() {
        City seattle = cityRepository.findByCity("Seattle");
        City spokane = cityRepository.findByCity("Spokane");

        List<String> path = routeService.showPath(seattle, spokane);

        assertEquals(
                List.of("Seattle", "Ellensburg", "Spokane"),
                path
        );
    }

    @Test
    void getDistance_shouldReturnShortestDistanceFromSeattleToSpokane() {
        City seattle = cityRepository.findByCity("Seattle");
        City spokane = cityRepository.findByCity("Spokane");

        Double distance = routeService.getDistance(seattle, spokane);

        assertEquals(246.8, distance, 0.001);
    }

    @Test
    void showPath_shouldReturnShortestPathFromSeattleToDenver() {
        City seattle = cityRepository.findByCity("Seattle");
        City denver = cityRepository.findByCity("Denver");

        List<String> path = routeService.showPath(seattle, denver);

        assertEquals(
                List.of("Seattle", "Ellensburg", "Spokane", "Salt Lake City", "Denver"),
                path
        );
    }

    @Test
    void getDistance_shouldReturnShortestDistanceFromSeattleToDenver() {
        City seattle = cityRepository.findByCity("Seattle");
        City denver = cityRepository.findByCity("Denver");

        Double distance = routeService.getDistance(seattle, denver);

        assertEquals(1166.9, distance, 0.001);
    }

    @Test
    void showPath_shouldReturnShortestPathFromSanFranciscoToSanDiego() {
        City sanFrancisco = cityRepository.findByCity("San Francisco");
        City sanDiego = cityRepository.findByCity("San Diego");

        List<String> path = routeService.showPath(sanFrancisco, sanDiego);

        assertEquals(
                List.of("San Francisco", "Los Angeles", "San Diego"),
                path
        );
    }

    @Test
    void getDistance_shouldReturnShortestDistanceFromSanFranciscoToSanDiego() {
        City sanFrancisco = cityRepository.findByCity("San Francisco");
        City sanDiego = cityRepository.findByCity("San Diego");

        Double distance = routeService.getDistance(sanFrancisco, sanDiego);

        assertEquals(458.9, distance, 0.001);
    }

    @Test
    void contextLoads() {
        assertNotNull(routeService);
    }
}