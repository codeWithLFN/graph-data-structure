package com.codewithlfn;

public class Main {
    public static void main(String[] args) {
        Graph routeMap = new Graph();

        // add the cities as vertices
        routeMap.addVertex("Soshanguve");
        routeMap.addVertex("Pretoria CBD");
        routeMap.addVertex("Centurion");
        routeMap.addVertex("Mamelodi");

        // connect the cities with routes
        routeMap.addEdge("Soshanguve", "Pretoria CBD");
        routeMap.addEdge("Mamelodi", "Pretoria CBD");
        routeMap.addEdge("Pretoria CBD", "Centurion");

        // print the full map to show all connections
        System.out.println("--- Gauteng City Route Map ---");
        routeMap.printGraph();
    }
}