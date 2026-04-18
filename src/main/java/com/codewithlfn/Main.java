package com.codewithlfn;

public class Main {
    public static void main(String[] args) {
        Graph routeMap = new Graph();

        // 1. Add our vertices (Cities in Gauteng)
        routeMap.addVertex("Soshanguve");
        routeMap.addVertex("Pretoria CBD");
        routeMap.addVertex("Centurion");
        routeMap.addVertex("Mamelodi");

        // 2. Add our edges (Routes between the cities)
        routeMap.addEdge("Soshanguve", "Pretoria CBD");
        routeMap.addEdge("Mamelodi", "Pretoria CBD");
        routeMap.addEdge("Pretoria CBD", "Centurion");

        // 3. Demonstrate the usage by printing the graph
        System.out.println("--- Gauteng City Route Map ---");
        routeMap.printGraph();
    }
}