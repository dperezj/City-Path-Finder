package com.dperezj.citypathfinder.service;

import com.dperezj.citypathfinder.model.*;
import com.dperezj.citypathfinder.repository.CityRepository;
import com.dperezj.citypathfinder.repository.RoadRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class RouteService {
    private final RoadRepository roadRepository;
    private final CityRepository cityRepository;
    private HashMap<City, ArrayList<Road>> cityMap;
    public RouteService(RoadRepository roadRepository, CityRepository cityRepository) {
        this.roadRepository = roadRepository;
        this.cityRepository = cityRepository;
        cityMap = new HashMap<>();

    }
    @PostConstruct
    private void init() {
        loadGraph();
    }
    private static class CityDistance {
        City city;
        double distance;

        CityDistance(City city, double distance) {
            this.city = city;
            this.distance = distance;
        }
    }

    private void loadGraph() {
        cityMap.clear();

        List<City> cities = cityRepository.findAll();

        for (City city : cities) {
            cityMap.putIfAbsent(city, new ArrayList<>());

            List<Road> roads = roadRepository.findByOrigin(city.getCity());

            if (roads != null) {
                cityMap.get(city).addAll(roads);
            }
        }
    }

    public Double getDistance(City city1, City city2) {
        HashMap<City, City> path = shortestPath(city1, city2);

        City pointer = city2;
        double distance = 0;
        Set<City> visited = new HashSet<>();

        while (path.get(pointer) != null && !visited.contains(pointer)) {
            visited.add(pointer);

            City currentCity = pointer;
            City previousCity = path.get(pointer);

            Road road = roadRepository.findByOriginAndDestination(
                    previousCity.getCity(),
                    currentCity.getCity()
            );

            distance += road.getDistance_miles();
            pointer = previousCity;
        }

        return distance;
    }

    public List<String> showPath(City city1, City city2){
        //ToDo haz el distrazzz papiiiiiii
        HashMap<City,City> path = shortestPath(city1,city2);
        Set<City> visited = new HashSet<>();

        List<String> paths = new ArrayList<>();
        City pointer = city2;
        while(pointer!=null && !visited.contains(pointer)){
            visited.add(pointer);
            City currentCity = pointer;
            paths.add(currentCity.getCity());
            pointer = path.get(pointer);
        }
        Collections.reverse(paths);
        return paths;
    }

    private HashMap<City, City> shortestPath(City start, City end) {
        HashMap<City, Double> distance = new HashMap<>();
        HashMap<City, City> previous = new HashMap<>();

        PriorityQueue<CityDistance> pq =
                new PriorityQueue<>((a, b) -> Double.compare(a.distance, b.distance));

        distance.put(start, 0.0);
        pq.offer(new CityDistance(start, 0.0));

        while (!pq.isEmpty()) {
            CityDistance currentData = pq.poll();

            City currentCity = currentData.city;
            double currentDistance = currentData.distance;

            if (currentDistance > distance.getOrDefault(currentCity, Double.MAX_VALUE)) {
                continue;
            }

            if (currentCity.equals(end)) {
                break;
            }

            for (Road road : cityMap.getOrDefault(currentCity, new ArrayList<>())) {
                City neighbor = cityRepository.findByCity(road.getDestination());

                double newDistance = currentDistance + road.getDistance_miles();

                if (newDistance < distance.getOrDefault(neighbor, Double.MAX_VALUE)) {
                    distance.put(neighbor, newDistance);
                    previous.put(neighbor, currentCity);
                    pq.offer(new CityDistance(neighbor, newDistance));
                }
            }
        }

        return previous;
    }

}
