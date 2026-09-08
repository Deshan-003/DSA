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

    public List<String> alphabeticalLocations() {
        return displayNames(alphabetical.inOrder());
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
