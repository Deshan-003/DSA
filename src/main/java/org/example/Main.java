package org.example;

import org.example.core.Console;
import org.example.module1.RoutePlanner;
import org.example.module2.DataSorter;
import org.example.module3.PerformanceAnalyzer;

public final class Main {
    private Main() {}

    public static void main(String[] args) {
        Console.launch(System.in, System.out, Main::run);
    }

    public static void run(Console console) {
        RoutePlanner routePlanner = new RoutePlanner();
        while (true) {
            int choice = console.menu("DSA | Smart City and Algorithm Suite", """
                    1. Smart City Route Planner
                    2. Data Sorter
                    3. Algorithm Performance Analyzer
                    4. Exit
                    """, 1, 4);
            switch (choice) {
                case 1 -> routePlanner.run(console);
                case 2 -> DataSorter.run(console);
                case 3 -> PerformanceAnalyzer.run(console);
                case 4 -> {
                    console.out().println("Goodbye.");
                    return;
                }
                default -> throw new AssertionError("Unreachable menu choice");
            }
        }
    }
}
