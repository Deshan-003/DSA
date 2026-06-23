# DSA codebase summary

## Project overview

DSA is a console-based Java project that demonstrates graph traversal, binary search trees, sorting, and basic algorithm timing. The main menu opens a city route planner, a sorting comparison, or a performance analyzer. The application uses Java standard-library classes for console input, collections, random data, and timing. Its data lives in memory for the duration of each module invocation.

The [README](README.md) describes the project goals. The sections below describe what the current code does, including where its output diverges from those goals.

## Project layout

| Path | Role |
|---|---|
| [`pom.xml`](pom.xml) | Maven project configuration for `org.example:DSAnew:1.0-SNAPSHOT`. It sets Java source and target to 25 and declares no external dependencies. |
| [`org.example.Main`](src/main/java/org/example/Main.java) | Full application entry point. Menu options 1, 2, and 3 open the modules. Option 4 exits. |
| [`Module1`](src/main/java/Module1) | City locations, roads, graph traversals, and a location-name tree. |
| [`Module2`](src/main/java/Module2) | Integer input, three sorting implementations, and a timing table. |
| [`Module3`](src/main/java/Module3) | Integer tree and a separate search and sort timing demo. |

All Java code is under `src/main/java`. There is no `src/test` directory. Despite its name, `Module2.TestInput` is a runnable console entry point.

## Module 1 — Smart City Route Planner

[RoutePlanner.java](src/main/java/Module1/RoutePlanner.java) owns the submenu. Each time the main menu opens it, `Main` constructs a new planner with a new graph and tree. The graph starts empty because the call to `loadSampleData()` is commented out. Select `0` to leave the planner. Opening it again starts a new map.

| Class | Responsibility |
|---|---|
| [`RoutePlanner`](src/main/java/Module1/RoutePlanner.java) | Reads menu input, updates the graph and tree when locations change, and delegates road and traversal operations. |
| [`Graph`](src/main/java/Module1/Graph.java) | Stores an undirected adjacency list in a `LinkedHashMap<String, List<String>>`. A road adds a neighbor in both directions. Removing a location removes its incident roads as well. |
| [`BST`](src/main/java/Module1/BST.java) | Stores location names in an unbalanced binary search tree. It compares names case-insensitively and uses in-order traversal to print them alphabetically. |
| [`GraphModuleMain`](src/main/java/Module1/GraphModuleMain.java) | Alternate entry point for running the planner. Its menu entries for Modules 2 and 3 display placeholder messages. |

The planner can add or remove locations and roads, list connections, print a breadth-first traversal, print a depth-first traversal, and display locations alphabetically. BFS uses a queue. DFS uses an explicit stack. Both track visited locations and print the locations reachable from the starting point. The graph stores unweighted roads, and the menu exposes traversal order only.

For example, add `City Hall`, `Park`, and `Library`, then connect `City Hall` to `Park` and `Library` in that order. Starting at `City Hall`, BFS prints `City Hall Park Library`, while DFS prints `City Hall Library Park` because it pops the last neighbor pushed onto the stack.

## Module 2 — Data Sorter

[`TestInput.main`](src/main/java/Module2/TestInput.java) reads the input mode, delegates array creation to [`DataInput`](src/main/java/Module2/DataInput.java), and calls [`SortComparison.showResults`](src/main/java/Module2/SortComparison.java). Option `1` accepts manually entered integers. The random-input option generates integers from `0` through `999`.

[`PerformanceTimer`](src/main/java/Module2/PerformanceTimer.java) clones the input separately for each algorithm. It times the sort call using `System.nanoTime()` after cloning. `SortComparison` prints one elapsed time per algorithm, and `TestInput` then prints the original array.

| Algorithm | Implementation | Time complexity |
|---|---|---|
| [Bubble Sort](src/main/java/Module2/BubbleSort.java) | Repeatedly swaps adjacent out-of-order elements. This version always runs all passes. | `O(n²)` for all input orders |
| [Merge Sort](src/main/java/Module2/MergeSort.java) | Recursively sorts halves and merges them using temporary arrays. | `O(n log n)` |
| [Quick Sort](src/main/java/Module2/QuickSort.java) | Partitions around the last element, then recursively sorts the partitions. Already sorted arrays and arrays of identical values can produce unbalanced partitions. | `O(n log n)` on average, `O(n²)` in the worst case |

## Module 3 — Algorithm Performance Analyzer

[`Main.runModule3`](src/main/java/org/example/Main.java#L60) offers two paths.

1. **Binary search tree.** [`BinarySearchTree`](src/main/java/Module3/BinarySearchTree.java) inserts integers recursively and ignores duplicate values. An in-order traversal prints the values in ascending order and copies them into an array. This class also has a standalone `main` method.
2. **Performance table.** The program generates arrays of `100`, `500`, and `1,000` random integers using [`PerformanceAnalyzer.ArrayCreate`](src/main/java/Module3/PerformanceAnalyzer.java). For each array, it takes the last value as the search key and copies the input for the sort. It prints one `System.nanoTime()` measurement for each operation at each size. [`PerformanceAnalyzer.main`](src/main/java/Module3/PerformanceAnalyzer.java#L23) repeats this benchmark as a standalone program.

Module 3 has its own [`SearchingAlgorithms`](src/main/java/Module3/SearchingAlgorithms.java) and [`SortingAlgorithms`](src/main/java/Module3/SortingAlgorithms.java) classes. The integer tree demo shows insertion and traversal. The timing menu does not run a binary search.

## Known behavior and limitations

| Area | What happens |
|---|---|
| Sorter input | `Main` and `TestInput` each create a `Scanner` over `System.in`. Opening Module 2 from `Main` with piped input reproduced a `NoSuchElementException` at the sorter prompt. The standalone sorter accepted the same dataset. |
| Sorter output | The algorithms sort cloned arrays and the timer discards the clones after measuring them. With input `3 1 2`, the console prints `3 1 2` after the timing table. |
| Linear search timing | Both benchmark entry points call the empty `linearSearch` method. The implemented method is spelled `linearsearch` and returns the first matching index or `-1`. The benchmark times the empty call. |
| Bubble sort timing | Module 3's `bubbleSort` resets `swapped` to `false` and never sets it to `true`, so it exits after the first pass. Module 2 uses its own full-pass implementation. |
| Duplicate integers in the tree | The tree skips duplicates, but the result array is allocated using the original input count. For the input `3 1 3`, the printed result array contains `1 3 0`, with the final zero left at its default value. |
| City location names | The graph treats `Park` and `park` as distinct names. The tree treats them as the same name, so its alphabetical listing can differ from the graph. |
| Timing method | Both timing screens take a single measurement per case with no warm-up or averaging. The output is a demo of elapsed time and can vary by run. |

## Build and run

Use JDK 25 and Maven from the repository root for the configured build.

```powershell
mvn compile
java -cp target/classes org.example.Main
```

In an IDE, open the Maven project and run `org.example.Main`. After compiling, any of the standalone entry points can be run with the same classpath.

```powershell
java -cp target/classes Module1.GraphModuleMain
java -cp target/classes Module2.TestInput
java -cp target/classes Module3.BinarySearchTree
java -cp target/classes Module3.PerformanceAnalyzer
```

The source files were compiled directly with `javac` 24. The city graph example, the standalone sorter, and the three-row analyzer screen were exercised from the console. The duplicate-tree output and the integrated sorter's piped-input failure were also reproduced. The Maven build configured for Java 25 was not run because `mvn` was unavailable on the shell path.
