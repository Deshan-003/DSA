package Module1;

import org.example.core.Console;
import org.example.module1.RoutePlanner;

/** Compatibility entry point for launching the route planner directly. */
public final class GraphModuleMain {
    private GraphModuleMain() {}

    public static void main(String[] args) {
        Console.launch(System.in, System.out, new RoutePlanner()::run);
    }
}
