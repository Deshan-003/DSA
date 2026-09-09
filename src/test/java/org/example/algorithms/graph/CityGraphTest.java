package org.example.algorithms.graph;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CityGraphTest {
    @Test
    void emptyGraphAndInvalidEndpointsAreSafe() {
        var graph = new CityGraph();
        assertEquals(0, graph.roadCount());
        assertTrue(graph.alphabeticalLocations().isEmpty());
        assertTrue(graph.connections().isEmpty());
        assertFalse(graph.removeLocation("missing"));
        assertThrows(IllegalArgumentException.class, () -> graph.addLocation(" "));
        assertThrows(IllegalArgumentException.class, () -> graph.addRoad("A", "B", 1));
        assertThrows(IllegalArgumentException.class, () -> graph.removeRoad("A", "B"));
        assertThrows(IllegalArgumentException.class, () -> graph.breadthFirst("A"));
        assertThrows(IllegalArgumentException.class, () -> graph.depthFirst("A"));
        assertThrows(IllegalArgumentException.class, () -> graph.fewestRoads("A", "B"));
        assertThrows(IllegalArgumentException.class, () -> graph.lowestWeight("A", "B"));
    }

    @Test
    void locationNamesAreTrimmedAndCaseInsensitiveAcrossGraphAndTree() {
        var graph = new CityGraph();
        assertTrue(graph.addLocation(" park "));
        assertTrue(graph.addLocation("City Hall"));
        assertFalse(graph.addLocation("  PARK"));
        assertEquals(List.of("City Hall", "park"), graph.alphabeticalLocations());
        assertEquals(List.of("City Hall"), graph.breadthFirst("CITY HALL"));
        assertTrue(graph.removeLocation(" PArk "));
        assertEquals(List.of("City Hall"), graph.alphabeticalLocations());
        assertEquals(List.of("City Hall"), List.copyOf(graph.connections().keySet()));
    }

    @Test
    void roadsAreUndirectedUniqueAndCountedOnce() {
        var graph = graph("A", "B", "C");
        assertThrows(IllegalArgumentException.class, () -> graph.addRoad("A", "a", 1));
        assertThrows(IllegalArgumentException.class, () -> graph.addRoad("A", "B", 0));
        assertThrows(IllegalArgumentException.class, () -> graph.addRoad("A", "B", -3));
        assertTrue(graph.addRoad("A", "B", 4));
        assertFalse(graph.addRoad("b", "a", 9));
        assertEquals(1, graph.roadCount());
        assertEquals(List.of(new CityGraph.Road("B", 4)), graph.connections().get("A"));
        assertEquals(List.of(new CityGraph.Road("A", 4)), graph.connections().get("B"));
        assertTrue(graph.connections().get("C").isEmpty());
        assertThrows(UnsupportedOperationException.class, () -> graph.connections().clear());
        assertThrows(UnsupportedOperationException.class, () -> graph.connections().get("A").clear());
        assertTrue(graph.removeRoad("B", "a"));
        assertFalse(graph.removeRoad("A", "B"));
        assertEquals(0, graph.roadCount());
        assertTrue(graph.connections().get("A").isEmpty());
        assertTrue(graph.connections().get("B").isEmpty());
    }

    @Test
    void removingLocationAlsoRemovesAllIncidentRoads() {
        var graph = graph("B", "A", "C", "D");
        graph.addRoad("A", "B", 1);
        graph.addRoad("B", "C", 1);
        graph.addRoad("C", "D", 1);
        assertTrue(graph.removeLocation("b"));
        assertEquals(List.of("A", "C", "D"), graph.alphabeticalLocations());
        assertTrue(graph.connections().get("A").isEmpty());
        assertEquals(List.of(new CityGraph.Road("D", 1)), graph.connections().get("C"));
        assertEquals(1, graph.roadCount());
    }

    private static CityGraph graph(String... names) {
        var graph = new CityGraph();
        for (String name : names) {
            graph.addLocation(name);
        }
        return graph;
    }
}
