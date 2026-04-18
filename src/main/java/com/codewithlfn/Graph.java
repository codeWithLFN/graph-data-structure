package com.codewithlfn;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class Graph {
    // We use a map to store the adjacency list for our graph
    private Map<String, List<String>> cityConnections;

    public Graph() {
        cityConnections = new HashMap<>();
    }

    // This method adds a new city (vertex) to the graph
    public void addVertex(String cityName) {
        cityConnections.putIfAbsent(cityName, new ArrayList<>());
    }

    // This method creates a two-way route (edge) between two cities
    public void addEdge(String cityOne, String cityTwo) {
        // First we make sure both cities exist in our map
        cityConnections.putIfAbsent(cityOne, new ArrayList<>());
        cityConnections.putIfAbsent(cityTwo, new ArrayList<>());

        // Add the connection in both directions for an undirected graph
        cityConnections.get(cityOne).add(cityTwo);
        cityConnections.get(cityTwo).add(cityOne);
    }

    // Prints out the graph so we can see all the connections
    public void printGraph() {
        for (String city : cityConnections.keySet()) {
            System.out.println("City: " + city + " is connected to -> " + cityConnections.get(city));
        }
    }
}
