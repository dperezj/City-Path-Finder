package com.dperezj.citypathfinder.service;

import com.dperezj.citypathfinder.model.City;
import com.dperezj.citypathfinder.model.Road;
import com.dperezj.citypathfinder.repository.CityRepository;
import com.dperezj.citypathfinder.repository.RoadRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class RouteServiceTest {

    private CityRepository cityRepository;
    private RoadRepository roadRepository;
    private RouteService routeService;

    private City seattle;
    private City tacoma;
    private City olympia;
    private City portland;

    @BeforeEach
    void setUp() {
        cityRepository = mock(CityRepository.class);
        roadRepository = mock(RoadRepository.class);

        seattle = new City();
        seattle.setCity("Seattle");

        tacoma = new City();
        tacoma.setCity("Tacoma");

        olympia = new City();
        olympia.setCity("Olympia");

        portland = new City();
        portland.setCity("Portland");

        when(cityRepository.findAll()).thenReturn(
                List.of(seattle, tacoma, olympia, portland)
        );

        when(cityRepository.findByCity("Seattle")).thenReturn(seattle);
        when(cityRepository.findByCity("Tacoma")).thenReturn(tacoma);
        when(cityRepository.findByCity("Olympia")).thenReturn(olympia);
        when(cityRepository.findByCity("Portland")).thenReturn(portland);

        when(roadRepository.findByOrigin("Seattle")).thenReturn(
                List.of(
                        new Road("Seattle", "Tacoma", 50.0),
                        new Road("Seattle", "Portland", 200.0)
                )
        );

        when(roadRepository.findByOrigin("Tacoma")).thenReturn(
                List.of(new Road("Tacoma", "Olympia", 30.0))
        );

        when(roadRepository.findByOrigin("Olympia")).thenReturn(
                List.of(new Road("Olympia", "Portland", 100.0))
        );

        when(roadRepository.findByOrigin("Portland")).thenReturn(
                List.of()
        );

        when(roadRepository.findByOriginAndDestination("Seattle", "Tacoma"))
                .thenReturn(new Road("Seattle", "Tacoma", 50.0));

        when(roadRepository.findByOriginAndDestination("Tacoma", "Olympia"))
                .thenReturn(new Road("Tacoma", "Olympia", 30.0));

        when(roadRepository.findByOriginAndDestination("Olympia", "Portland"))
                .thenReturn(new Road("Olympia", "Portland", 100.0));

        routeService = new RouteService(roadRepository, cityRepository);
    }

    @Test
    void showPath_shouldReturnShortestPathAsCityNames() {
        List<String> path = routeService.showPath(seattle, portland);

        assertEquals(
                List.of("Seattle", "Tacoma", "Olympia", "Portland"),
                path
        );
    }

    @Test
    void getDistance_shouldReturnTotalShortestDistance() {
        Double distance = routeService.getDistance(seattle, portland);

        assertEquals(180.0, distance);
    }
}
