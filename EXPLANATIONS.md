# Problem Explanations

Auxiliary space excludes the input.

## 02.1.1 Find Duplicates

**Problem statement:** List each value that appears more than once, one time each, in first-appearance order.

**Input and output:** n and n integers -> list of duplicated values

**Approach and algorithm:** Count every value in a LinkedHashMap, then keep the values whose count is above 1.

**Dry run:** Input `[4,2,4,3,2,4]`. Counts grow to `{4=1}`, `{4=1,2=1}`, `{4=2,2=1}`, `{4=2,2=1,3=1}`, `{4=2,2=2,3=1}`, `{4=3,2=2,3=1}`. Keep counts above 1: `[4, 2]`.

**Correctness invariant:** After processing the first i elements, the map holds the exact count of each value among them.

**Time complexity:** O(n) average

**Auxiliary space:** O(u), u = distinct values

**Common mistake:** Adding a value to the answer every time it is seen again lists `4` twice for `[4,4,4]`.

## 02.1.2 First Non-Repeating Character

**Problem statement:** Find the first character that occurs exactly once (case-sensitive, spaces count).

**Input and output:** one line of text -> character and 0-based index, or a message

**Approach and algorithm:** Pass 1 counts characters. Pass 2 scans the text left to right and returns the first with count 1.

**Dry run:** Input `swiss`. Counts: s=3, w=1, i=1. Index 0 `s` has 3, so skip. Index 1 `w` has 1, so answer `w` at 1.

**Correctness invariant:** During pass 2, every index already passed holds a repeated character.

**Time complexity:** O(n) average

**Auxiliary space:** O(c), c = distinct characters

**Common mistake:** Looping over the HashMap to find a count of 1 fails because HashMap does not keep text order.

## 02.1.3 Group Anagrams

**Problem statement:** Group words that use exactly the same letters. Groups and words keep input order; matching is case-sensitive.

**Input and output:** n and n words, one per line -> baseline groups, improved groups, match flag

**Approach and algorithm:**

**Baseline (oracle):** take each unused word and compare it with every later unused word by crossing off letters.

**Improved:** sort each word's letters and use the result as a HashMap key.

**Dry run:** Input `eat, tea, tan`. `eat` gives key `aet`, group `[eat]`. `tea` gives `aet`, group `[eat, tea]`. `tan` gives `ant`, a new group. Result `[[eat, tea], [tan]]`.

**Correctness invariant:** After i words, each processed word is in exactly one group, and two words share a group exactly when their sorted letters are equal.

**Time complexity:** Baseline O(n^2 x L^2); improved O(n x L log L) average (L = longest word)

**Auxiliary space:** Baseline O(n x L); improved O(n x L)

**Common mistake:** Using the sum of character codes as the key fails: `ad` and `bc` have the same sum but are not anagrams.

## 02.1.4 Array Intersection

**Problem statement:** Return the values present in both arrays, without repeats, in first-array order.

**Input and output:** two arrays (each as n then n integers) -> common values

**Approach and algorithm:** Put the second array in a HashSet. Walk the first array and add matches to a LinkedHashSet.

**Dry run:** First `[4,9,5,9,4]`, second `[9,4,9,8]`. Set = {4,8,9}. 4 is added, 9 is added, 5 is skipped, the later 9 and 4 are already there. Result `[4, 9]`.

**Correctness invariant:** After i elements of the first array, the result holds exactly the distinct values among them that are in the second array.

**Time complexity:** O(n + m) average

**Auxiliary space:** O(n + m)

**Common mistake:** Collecting matches in a list repeats values when the first array has duplicates.

## 02.1.5 Unsorted Two Sum

**Problem statement:** Find two different indices whose values add to the target. The first pair completed during a left-to-right scan is returned.

**Input and output:** n, n integers, target -> two 0-based indices, or a message

**Approach and algorithm:**

**HashMap approach:** for each value, compute `needed = target - value`. If `needed` is in the map, return both indices; otherwise store the value with its index.

**Dry run:** `[11,2,15,7]`, target 9:

| i | value | needed | found? | map after |
|---|---|---|---|---|
| 0 | 11 | -2 | no | {11:0} |
| 1 | 2 | 7 | no | {11:0, 2:1} |
| 2 | 15 | -6 | no | {11:0, 2:1, 15:2} |
| 3 | 7 | 2 | yes, index 1 | returns (1, 3) |

**Correctness invariant:** Before index i is processed, the map holds only earlier elements, and no pair among them adds to the target.

**Time complexity:** O(n) average

**Auxiliary space:** O(n)

**Common mistake:** Storing all values first and then searching can pair an element with itself: `[3]`, target 6.

## 02.2.1 Bubble Sort

**Problem statement:** Sort an array in ascending order by swapping adjacent elements.

**Input and output:** n and n integers -> sorted array

**Approach and algorithm:** Each pass moves the largest unsorted value to the end. Stop early if a pass makes no swap.

**Dry run:** `[5,1,4,2]`. Pass 1: `[1,5,4,2]`, `[1,4,5,2]`, `[1,4,2,5]`. Pass 2: `[1,2,4,5]`. Pass 3: no swap, stop.

**Correctness invariant:** After p passes, the last p positions hold the p largest values in sorted order.

**Time complexity:** Best O(n), average and worst O(n^2)

**Auxiliary space:** O(1)

**Common mistake:** Running the inner loop with `i <= end` reads `numbers[end + 1]`, which is out of bounds on the first pass.

## 02.2.2 Selection Sort

**Problem statement:** Sort an array in ascending order by repeatedly choosing the smallest remaining value.

**Input and output:** n and n integers -> sorted array

**Approach and algorithm:** Find the smallest value in the unsorted part and swap it into the next position.

**Dry run:** `[64,25,12,22]`. Swap 12 to index 0: `[12,25,64,22]`. Swap 22 to index 1: `[12,22,64,25]`. Swap 25 to index 2: `[12,22,25,64]`.

**Correctness invariant:** Before iteration `start`, positions 0 to start-1 hold the smallest values in sorted order.

**Time complexity:** O(n^2) in all cases

**Auxiliary space:** O(1)

**Common mistake:** Saving only the smallest value, not its index, and writing it into position `start` overwrites an element: `[3,1]` becomes `[1,1]`.

## 02.2.3 Sort Nearly Sorted Data

**Problem statement:**

**Nearly sorted** (k-sorted) means every element is at most k positions from where it belongs in sorted order. Sort such data, and reject input that is not k-sorted.

**Input and output:** n, n integers, k -> baseline result, improved result, match flag

**Approach and algorithm:**

**Check:** any element more than k places to the left must not be larger than the current one.

**Baseline (oracle):** selection-style sort on a copy.

**Improved:** keep a min-heap. Once it holds k+1 values, remove the smallest into the result. Drain the heap at the end.

**Dry run:** `[6,5,3,2,8,10,9]`, k=3. Add 6,5,3,2: output 2. Add 8: output 3. Add 10: output 5. Add 9: output 6. Drain 8,9,10. Result `[2,3,5,6,8,9,10]`.

**Correctness invariant:** The next smallest remaining value is always in the heap when it is removed, so the output is always a sorted prefix of the answer.

**Time complexity:** Check O(n); baseline O(n^2); improved O(n log(k+1))

**Auxiliary space:** Baseline O(n) for its copy; improved O(min(k+1, n)) heap plus O(n) result

**Common mistake:** A heap of only k values is too small: for `[2,1]`, k=1, it would output 2 before seeing 1.

## Baseline vs improved

Both programs with two solutions print both results and `Match: true` when they agree. `tests/RunTests.java` also compares them on 30 random inputs each, using a fixed seed. Agreement on tests is evidence of correctness, not a proof.
