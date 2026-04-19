package com.codewithlfn;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Graph {
    // we store each city and its list of connected cities here
    private Map<String, List<String>> cityConnections;

    public Graph() {
        cityConnections = new HashMap<>();
    }

    // adds a new city to our map if it is not already there
    public void addVertex(String cityName) {
        cityConnections.putIfAbsent(cityName, new ArrayList<>());
    }

    // links two cities together, works both ways since roads go both directions
    public void addEdge(String cityOne, String cityTwo) {
        // make sure both cities are in the map before linking them
        cityConnections.putIfAbsent(cityOne, new ArrayList<>());
        cityConnections.putIfAbsent(cityTwo, new ArrayList<>());

        // add each city to the other ones list
        cityConnections.get(cityOne).add(cityTwo);
        cityConnections.get(cityTwo).add(cityOne);
    }

    // shows every city and which other cities it connects to
    public void printGraph() {
        for (String city : cityConnections.keySet()) {
            System.out.println(city + " --> " + cityConnections.get(city));
        }
    }
}