package com.dperezj.citypathfinder.graph;

import com.dperezj.citypathfinder.model.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RoadGraph {
    private List<Road> roads;
    private Map<String,ArrayList<Road>> cityMap;

    public RoadGraph(List<Road> roads, List<City> cities) {
        this.roads = roads;
        initCityMap();
    }
    public void addRoad(Road road) {
        roads.add(road);
    }
    private void initCityMap() {
        cityMap = new HashMap<String, ArrayList<Road>>();
        for (Road road : roads) {
            if(!cityMap.containsKey(road.getOrigin())) {
                cityMap.put(road.getOrigin(), new ArrayList<>());
            }
            cityMap.get(road.getOrigin()).add(road);
        }
    }


}
