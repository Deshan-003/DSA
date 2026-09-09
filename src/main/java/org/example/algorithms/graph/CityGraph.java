package org.example.algorithms.graph;

import org.example.structures.BinarySearchTree;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.PriorityQueue;
import java.util.Set;

public final class CityGraph {
    private final Map<String, Location> locations = new LinkedHashMap<>();
    private final BinarySearchTree<String> alphabetical = new BinarySearchTree<>();
    private int roadCount;

    public boolean addLocation(String name) {
        String key = key(name);
        if (locations.containsKey(key)) {
            return false;
        }
        locations.put(key, new Location(name.strip()));
        alphabetical.insert(key);
        return true;
    }

    public boolean removeLocation(String name) {
        String key = key(name);
        Location location = locations.remove(key);
        if (location == null) {
            return false;
        }
        for (String neighbor : location.roads.keySet()) {
            locations.get(neighbor).roads.remove(key);
        }
        roadCount -= location.roads.size();
        alphabetical.remove(key);
        return true;
    }

    public boolean addRoad(String first, String second, int weight) {
        String from = requireLocation(first);
        String to = requireLocation(second);
        if (from.equals(to)) {
            throw new IllegalArgumentException("A road needs two different locations.");
        }
        if (weight < 1) {
            throw new IllegalArgumentException("Road weight must be positive.");
        }
        if (locations.get(from).roads.putIfAbsent(to, weight) != null) {
            return false;
        }
        locations.get(to).roads.put(from, weight);
        roadCount++;
        return true;
    }

    public boolean removeRoad(String first, String second) {
        String from = requireLocation(first);
        String to = requireLocation(second);
        if (locations.get(from).roads.remove(to) == null) {
            return false;
        }
        locations.get(to).roads.remove(from);
        roadCount--;
        return true;
    }

    public int roadCount() {
        return roadCount;
    }

    public List<String> alphabeticalLocations() {
        return displayNames(alphabetical.inOrder());
    }

    public Map<String, List<Road>> connections() {
        Map<String, List<Road>> snapshot = new LinkedHashMap<>();
        for (Location location : locations.values()) {
            List<Road> roads = location.roads.entrySet().stream()
                    .map(edge -> new Road(locations.get(edge.getKey()).name, edge.getValue()))
                    .toList();
            snapshot.put(location.name, roads);
        }
        return Collections.unmodifiableMap(snapshot);
    }

    public List<String> breadthFirst(String start) {
        return displayNames(breadthFirstParents(requireLocation(start), null).keySet());
    }

    public List<String> depthFirst(String start) {
        List<String> order = new ArrayList<>();
        Set<String> visited = new HashSet<>();
        Deque<String> stack = new ArrayDeque<>();
        stack.push(requireLocation(start));
        while (!stack.isEmpty()) {
            String current = stack.pop();
            if (visited.add(current)) {
                order.add(current);
                for (String neighbor : locations.get(current).roads.keySet()) {
                    if (!visited.contains(neighbor)) {
                        stack.push(neighbor);
                    }
                }
            }
        }
        return displayNames(order);
    }

    public List<String> fewestRoads(String first, String second) {
        String from = requireLocation(first);
        String to = requireLocation(second);
        return buildRoute(breadthFirstParents(from, to), to);
    }

    public Optional<WeightedRoute> lowestWeight(String first, String second) {
        String from = requireLocation(first);
        String to = requireLocation(second);
        Map<String, String> parents = new HashMap<>();
        Map<String, Long> best = new HashMap<>();
        PriorityQueue<Candidate> pending = new PriorityQueue<>(
                Comparator.comparingLong(Candidate::weight).thenComparing(Candidate::key));
        parents.put(from, null);
        best.put(from, 0L);
        pending.add(new Candidate(from, 0));

        while (!pending.isEmpty()) {
            Candidate current = pending.remove();
            // A later relaxation can leave an older, more expensive entry in the queue.
            if (current.weight() != best.get(current.key())) {
                continue;
            }
            if (current.key().equals(to)) {
                return Optional.of(new WeightedRoute(buildRoute(parents, to), current.weight()));
            }
            for (var edge : locations.get(current.key()).roads.entrySet()) {
                String neighbor = edge.getKey();
                long cost = current.weight() + edge.getValue();
                if (cost < best.getOrDefault(neighbor, Long.MAX_VALUE)) {
                    best.put(neighbor, cost);
                    parents.put(neighbor, current.key());
                    pending.add(new Candidate(neighbor, cost));
                }
            }
        }
        return Optional.empty();
    }

    private Map<String, String> breadthFirstParents(String start, String destination) {
        Map<String, String> parents = new LinkedHashMap<>();
        Deque<String> queue = new ArrayDeque<>();
        parents.put(start, null);
        queue.add(start);
        while (!queue.isEmpty()) {
            String current = queue.remove();
            if (current.equals(destination)) {
                break;
            }
            for (String neighbor : locations.get(current).roads.keySet()) {
                if (!parents.containsKey(neighbor)) {
                    parents.put(neighbor, current);
                    queue.add(neighbor);
                }
            }
        }
        return parents;
    }

    private List<String> buildRoute(Map<String, String> parents, String destination) {
        if (!parents.containsKey(destination)) {
            return List.of();
        }
        Deque<String> route = new ArrayDeque<>();
        for (String location = destination; location != null; location = parents.get(location)) {
            route.push(location);
        }
        return displayNames(route);
    }

    private List<String> displayNames(Iterable<String> keys) {
        List<String> names = new ArrayList<>();
        for (String key : keys) {
            names.add(locations.get(key).name);
        }
        return List.copyOf(names);
    }

    private String requireLocation(String name) {
        String key = key(name);
        if (!locations.containsKey(key)) {
            throw new IllegalArgumentException("Location not found: " + name.strip());
        }
        return key;
    }

    private static String key(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Location name cannot be empty.");
        }
        return name.strip().toLowerCase(Locale.ROOT);
    }

    public record Road(String destination, int weight) {}
    public record WeightedRoute(List<String> locations, long totalWeight) {}
    private record Candidate(String key, long weight) {}

    private static final class Location {
        private final String name;
        private final Map<String, Integer> roads = new LinkedHashMap<>();

        private Location(String name) {
            this.name = name;
        }
    }
}
