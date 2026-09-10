# DSA — Smart City and Algorithm Suite

DSA is a Java console application for studying how data structures affect correctness and performance. Its three modules model a city as a graph, compare sorting algorithms on identical inputs, and explore search, binary search trees, and benchmark results.

## Build, run, and test

Use **JDK 25** and Maven 3.9. Maven compiles with Java release 25. The application uses the Java standard library at runtime and JUnit 5 for tests.

```sh
mvn compile
java -cp target/classes org.example.Main
mvn test
```

In an IDE, import `pom.xml` and run `org.example.Main`. Enter one menu choice per line. For a dataset, enter integers separated by spaces across one or more lines. Most submenus use `0` to return. The main menu uses `4` to exit. End-of-input exits cleanly.

The original standalone launch commands are still available.

```sh
java -cp target/classes Module1.GraphModuleMain
java -cp target/classes Module2.TestInput
java -cp target/classes Module3.BinarySearchTree
java -cp target/classes Module3.PerformanceAnalyzer
```

The standalone analyzer runs all benchmark distributions. Maven writes JUnit results to `target/surefire-reports`.

## Architecture

```mermaid
flowchart TD
    Entry["org.example.Main and compatibility entry points"] --> Console["core.Console"]
    Entry --> Planner["module1.RoutePlanner"]
    Entry --> Sorter["module2.DataSorter"]
    Entry --> Analyzer["module3.PerformanceAnalyzer and TreeDemo"]
    Planner --> Graph["algorithms.graph.CityGraph"]
    Graph --> Tree["structures.BinarySearchTree"]
    Analyzer --> Tree
    Analyzer --> Search["algorithms.searching.Searches"]
    Sorter --> Shared["core.Dataset, Measurements and Display"]
    Analyzer --> Shared
    Shared --> Sort["algorithms.sorting.SortAlgorithm"]
```

| Package | Responsibility |
|---|---|
| `org.example` | Integrated main menu |
| `org.example.core` | One scanner per launch, input validation, dataset generation, measurements and shared formatting |
| `org.example.module1`, `module2`, `module3` | Console flows for each module |
| `org.example.algorithms.graph` | Undirected city graph and path algorithms |
| `org.example.algorithms.sorting` | Bubble Sort, Merge Sort, and Quick Sort shared across the sorter and analyzer |
| `org.example.algorithms.searching` | Linear and Binary Search |
| `org.example.structures` | Generic binary search tree reused for city names and integers |
| `Module1`, `Module2`, `Module3` | Compatibility launchers for the original standalone class names |

## Module 1 — Smart City Route Planner

Add and remove locations and roads, list connections and the road count, traverse reachable locations with BFS or DFS, and list locations alphabetically using a BST. Locations are case-insensitive and retain the display spelling entered when they were added. Roads are undirected, unique between each pair, and removed automatically when an endpoint is deleted.

- Use option 9 to find the **fewest roads** using BFS. It ignores weights.
- Use option 10 to find the **lowest total weight** using Dijkstra. Enter a positive integer weight when adding a road, or enter `0` to use the default weight of `1`.
- Use option 11 to add the sample city. It keeps existing locations and roads. From City Hall to Airport, BFS uses three roads through Park. Dijkstra takes four roads through Hospital and School for a lower total weight of `9`.

A disconnected destination reports that no route exists. The plan remains available while switching modules in one application session. It starts empty on the next launch.

## Module 2 — Data Sorter

Enter a dataset manually or generate random, sorted, reverse-sorted, or duplicate-heavy integers. Each algorithm receives its own copy of the original array. The comparison shows the original and sorted values, measured time in nanoseconds, theoretical time and auxiliary-space complexity, and whether each result matches an ascending reference. The reference is prepared outside the measured code.

The sorter accepts arrays of up to 100,000 elements and previews the first 40 values for long outputs. Bubble Sort is skipped above 10,000 elements to keep the console responsive. Merge Sort and Quick Sort still run on the full input. Empty arrays, negative values and duplicates are supported.

## Module 3 — Algorithm Performance Analyzer

- **Tree demo.** Insert unique integers, view the in-order, pre-order and post-order traversals, search for a value, and see the exact-size ascending array. Height counts nodes along the longest root-to-leaf path. An empty tree has height 0.
- **Search comparison.** Linear Search runs on the original array and Binary Search runs on an ascending copy. Both return the first matching zero-based index in their own input, or `-1` for a miss. The two index values can differ because the arrays have different orders.
- **Benchmarks.** Compare all three sorts and both searches at 100, 500, 1,000, 5,000 and 10,000 elements. Choose one distribution or run random, sorted, reverse-sorted and duplicate-heavy inputs together.

Each benchmark row uses three warm-up runs followed by seven measurements. It reports the average, median and minimum in nanoseconds. The benchmark uses a fixed random seed. The searches use the same ascending copy and test a present value and a missing value. `System.nanoTime()` measures the algorithm call. Dataset preparation, copies of the original input, and console output happen outside that interval. Internal work such as Merge Sort's temporary buffer allocation is part of the algorithm.

## Time and auxiliary-space complexity

`n` is the number of array elements or tree nodes, `h` is tree height, `w` is the tree's maximum width, and `V` and `E` are the graph's vertex and road counts. Space bounds exclude the input and returned output.

| Operation | Time | Auxiliary space |
|---|---|---|
| Bubble Sort with early exit | Best `O(n)`. Average and worst `O(n²)`. | `O(1)` |
| Merge Sort with a shared work buffer | `O(n log n)` in all cases | `O(n)` |
| Median-of-three, three-way Quick Sort | Best `O(n)` for equal keys. Average `O(n log n)`. Worst `O(n²)`. | `O(log n)` worst-case stack by recursing on the smaller partition |
| Linear Search | Best `O(1)`. Worst `O(n)`. | `O(1)` |
| Binary Search for the first match | `O(log n)` on pre-sorted input | `O(1)` |
| BFS traversal and fewest-road path | `O(V + E)` | `O(V)` |
| Stack-based DFS traversal | `O(V + E)` | `O(V + E)`, including pending duplicate entries |
| Dijkstra with a binary heap | `O((V + E) log V)` in a simple graph | `O(V + E)` |
| BST insert, search and removal | `O(h)`. Worst `O(n)` for a skewed tree. | `O(1)` |
| BST traversal | `O(n)` | `O(h)` |
| BST height | `O(n)` | `O(w)` |
| BST node count | `O(1)` | `O(1)` |

## Known limitations

- This is an educational benchmark. Small JVM timings are approximate and machine-dependent. JIT compilation, garbage collection and system load affect the measurements.
- The graph supports positive-weight, undirected roads. The application stores data in memory.
- The BST is unbalanced. Inserting sorted values can produce a tree whose height equals the number of unique values.
- Sorter and tree screens abbreviate large printed arrays. The algorithms still process the entire dataset.
