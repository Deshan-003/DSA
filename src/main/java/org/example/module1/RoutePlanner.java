package org.example.module1;

import org.example.algorithms.graph.CityGraph;
import org.example.core.Console;

import java.util.List;
import java.util.stream.Collectors;

public final class RoutePlanner {
    private final CityGraph graph = new CityGraph();

    public void run(Console console) {
        while (true) {
            int choice = console.menu("Smart City Route Planner", """
                    1. Add location
                    2. Remove location
                    3. Add road
                    4. Remove road
                    5. List connections and road count
                    6. Breadth-first traversal
                    7. Depth-first traversal
                    8. List locations alphabetically (BST)
                    9. Find route with fewest roads (BFS)
                    10. Find route with lowest total weight (Dijkstra)
                    11. Load sample city
                    0. Back
                    """, 0, 11);
            try {
                switch (choice) {
                    case 0 -> { return; }
                    case 1 -> console.out().println(graph.addLocation(console.text("Location name: "))
                            ? "Location added." : "Location already exists.");
                    case 2 -> console.out().println(graph.removeLocation(console.text("Location name: "))
                            ? "Location and incident roads removed." : "Location not found.");
                    case 3 -> changeRoad(console, true);
                    case 4 -> changeRoad(console, false);
                    case 5 -> showConnections(console);
                    case 6 -> showTraversal(console, true);
                    case 7 -> showTraversal(console, false);
                    case 8 -> console.out().println("Alphabetical locations: " + graph.alphabeticalLocations());
                    case 9 -> showRoute(console, false);
                    case 10 -> showRoute(console, true);
                    case 11 -> loadSample(console);
                    default -> throw new AssertionError("Unreachable menu choice");
                }
            } catch (IllegalArgumentException invalid) {
                console.out().println(invalid.getMessage());
            }
        }
    }

    private void changeRoad(Console console, boolean add) {
        String from = console.text("First location: ");
        String to = console.text("Second location: ");
        if (add) {
            int weight = console.integer("Road weight (0 for default weight 1): ", 0, Integer.MAX_VALUE);
            console.out().println(graph.addRoad(from, to, Math.max(weight, 1))
                    ? "Road added." : "Road already exists.");
        } else {
            console.out().println(graph.removeRoad(from, to) ? "Road removed." : "Road not found.");
        }
    }

    private void showConnections(Console console) {
        var connections = graph.connections();
        if (connections.isEmpty()) {
            console.out().println("The city map is empty.");
        }
        connections.forEach((name, roads) -> {
            String neighbors = roads.stream()
                    .map(road -> road.destination() + " (" + road.weight() + ")")
                    .collect(Collectors.joining(", "));
            console.out().printf("%s: %s%n", name, roads.isEmpty() ? "(no roads)" : neighbors);
        });
        console.out().printf("Locations: %d | Roads: %d%n", connections.size(), graph.roadCount());
    }

    private void showTraversal(Console console, boolean breadthFirst) {
        String start = console.text("Starting location: ");
        List<String> order = breadthFirst ? graph.breadthFirst(start) : graph.depthFirst(start);
        console.out().printf("%s: %s%n", breadthFirst ? "BFS" : "DFS", String.join(" -> ", order));
    }

    private void showRoute(Console console, boolean weighted) {
        String from = console.text("Starting location: ");
        String to = console.text("Destination: ");
        if (weighted) {
            var route = graph.lowestWeight(from, to);
            if (route.isPresent()) {
                var found = route.get();
                console.out().printf("Lowest-weight route: %s (total weight %d)%n",
                        String.join(" -> ", found.locations()), found.totalWeight());
                return;
            }
        } else {
            List<String> route = graph.fewestRoads(from, to);
            if (!route.isEmpty()) {
                console.out().printf("Fewest-road route: %s (%d roads)%n",
                        String.join(" -> ", route), route.size() - 1);
                return;
            }
        }
        console.out().println("No route connects those locations.");
    }

    private void loadSample(Console console) {
        for (String name : List.of("City Hall", "Hospital", "Park", "School", "Market", "Airport")) {
            graph.addLocation(name);
        }
        graph.addRoad("City Hall", "Hospital", 2);
        graph.addRoad("City Hall", "Park", 5);
        graph.addRoad("Hospital", "School", 2);
        graph.addRoad("School", "Market", 2);
        graph.addRoad("Park", "Market", 5);
        graph.addRoad("Market", "Airport", 3);
        console.out().println("Sample locations and roads loaded. Existing entries were kept.");
    }
}
