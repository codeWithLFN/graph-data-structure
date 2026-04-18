package com.codewithlfn;

public class Main {
    public static void main(String[] args) {
        Graph graph = new Graph();

        // Add vertices
        graph.addVertex("A");
        graph.addVertex("B");
        graph.addVertex("C");
        graph.addVertex("D");

        // Add edges
        graph.addEdge("A", "B");
        graph.addEdge("A", "C");
        graph.addEdge("B", "D");
        graph.addEdge("C", "D");

        // Print graph
        System.out.println("Graph:");
        graph.printGraph();
    }
}