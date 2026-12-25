# Hashing, Sorting & Binary Search - Practice Portfolio

Week 2 DSA internship practice project in Java (17 or later). This version contains 8 problems on hashing and sorting; it does not include a binary search problem.

The code and documentation were generated with AI assistance, for learning, review, testing and adaptation.

**Topics:** hashing, frequency counting, comparison sorting, nearly sorted data, invariants and complexity.

**Data structures and algorithms:** arrays, strings, HashMap, LinkedHashMap, HashSet, LinkedHashSet, PriorityQueue (min-heap), bubble sort, selection sort, heap-based sort.

Full explanations for each problem are in [EXPLANATIONS.md](EXPLANATIONS.md). Test records are in [TEST_RESULTS.md](TEST_RESULTS.md).

## Problems and complexity

| # | Problem | Folder | Time | Auxiliary space |
|---|---|---|---|---|
| 02.1.1 | Find Duplicates | Hashing | O(n) average | O(u), u = distinct values |
| 02.1.2 | First Non-Repeating Character | Hashing | O(n) average | O(c), c = distinct characters |
| 02.1.3 | Group Anagrams | Hashing | Baseline O(n^2 x L^2); improved O(n x L log L) average (L = longest word) | Baseline O(n x L); improved O(n x L) |
| 02.1.4 | Array Intersection | Hashing | O(n + m) average | O(n + m) |
| 02.1.5 | Unsorted Two Sum | Hashing | O(n) average | O(n) |
| 02.2.1 | Bubble Sort | Sorting | Best O(n), average and worst O(n^2) | O(1) |
| 02.2.2 | Selection Sort | Sorting | O(n^2) in all cases | O(1) |
| 02.2.3 | Sort Nearly Sorted Data | Sorting | Check O(n); baseline O(n^2); improved O(n log(k+1)) | Baseline O(n) for its copy; improved O(min(k+1, n)) heap plus O(n) result |

## Compile and run

Open a terminal in `Week02-DSA`. A JDK (not only a JRE) is required.

Run a source file directly:

```
java Hashing/FindDuplicates.java
java Hashing/FirstNonRepeatingCharacter.java
java Hashing/GroupAnagrams.java
java Hashing/ArrayIntersection.java
java Hashing/UnsortedTwoSum.java
java Sorting/BubbleSort.java
java Sorting/SelectionSort.java
java Sorting/SortNearlySorted.java
```

Or compile first:

```
javac -d out Hashing/FindDuplicates.java
java -cp out FindDuplicates
```

Type the input when prompted.

## Sample inputs and outputs

Prompts are omitted from the output.

### Find Duplicates

Input:
```
6
4 2 4 3 2 4
```
Output:
```
Duplicates: [4, 2]
```

### First Non-Repeating Character

Input:
```
swiss
```
Output:
```
Character: w, Index: 1
```

### Group Anagrams

Input:
```
3
eat
tea
tan
```
Output:
```
Baseline: [[eat, tea], [tan]]
Improved: [[eat, tea], [tan]]
Match: true
```

### Array Intersection

Input:
```
5
4 9 5 9 4
4
9 4 9 8
```
Output:
```
Intersection: [4, 9]
```

### Unsorted Two Sum

Input:
```
4
11 2 15 7
9
```
Output:
```
Indices: 1 3
```

### Bubble Sort

Input:
```
4
5 1 4 2
```
Output:
```
Sorted: [1, 2, 4, 5]
```

### Selection Sort

Input:
```
4
64 25 12 22
```
Output:
```
Sorted: [12, 22, 25, 64]
```

### Sort Nearly Sorted Data

Input:
```
7
6 5 3 2 8 10 9
3
```
Output:
```
Baseline: [2, 3, 5, 6, 8, 9, 10]
Improved: [2, 3, 5, 6, 8, 9, 10]
Match: true
```

## Testing

```
java tests/RunTests.java
```

This compiles all 8 programs, runs the fixed cases and random comparisons, prints expected and actual output, and rewrites `TEST_RESULTS.md`.

## Assumptions

Array values and k fit in `int`. Input is well formed. Characters are compared as Java `char` values, so emoji are not handled as single characters. Words are one per line and surrounding spaces are trimmed.
