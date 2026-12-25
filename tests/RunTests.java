import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import javax.tools.ToolProvider;

/** Run from the Week02-DSA folder. Writes TEST_RESULTS.md from real program output. */
public class RunTests {
    // program, test type, input, expected output
    static final String[][] CASES = {
        {"Hashing/FindDuplicates", "Normal", "6\n4 2 4 3 2 4", "Duplicates: [4, 2]"},
        {"Hashing/FindDuplicates", "Normal (negatives)", "5\n-1 0 -1 5 6", "Duplicates: [-1]"},
        {"Hashing/FindDuplicates", "Boundary (empty)", "0", "Duplicates: []"},
        {"Hashing/FindDuplicates", "Boundary (single)", "1\n7", "Duplicates: []"},
        {"Hashing/FirstNonRepeatingCharacter", "Normal", "swiss", "Character: w, Index: 1"},
        {"Hashing/FirstNonRepeatingCharacter", "Normal (case)", "aAbBab", "Character: A, Index: 1"},
        {"Hashing/FirstNonRepeatingCharacter", "Boundary (all repeat)", "aabb", "No non-repeating character"},
        {"Hashing/FirstNonRepeatingCharacter", "Boundary (empty)", "", "No non-repeating character"},
        {"Hashing/FirstNonRepeatingCharacter", "Boundary (single)", "z", "Character: z, Index: 0"},
        {"Hashing/GroupAnagrams", "Normal", "6\neat\ntea\ntan\nate\nnat\nbat",
            "Baseline: [[eat, tea, ate], [tan, nat], [bat]]\nImproved: [[eat, tea, ate], [tan, nat], [bat]]\nMatch: true"},
        {"Hashing/GroupAnagrams", "Normal (duplicates, letter counts)", "4\naab\naba\nabb\naab",
            "Baseline: [[aab, aba, aab], [abb]]\nImproved: [[aab, aba, aab], [abb]]\nMatch: true"},
        {"Hashing/GroupAnagrams", "Boundary (no words)", "0", "Baseline: []\nImproved: []\nMatch: true"},
        {"Hashing/GroupAnagrams", "Boundary (empty strings)", "2\n\n", "Baseline: [[, ]]\nImproved: [[, ]]\nMatch: true"},
        {"Hashing/ArrayIntersection", "Normal", "5\n4 9 5 9 4\n4\n9 4 9 8", "Intersection: [4, 9]"},
        {"Hashing/ArrayIntersection", "Normal (negatives)", "3\n-2 -3 1\n2\n-3 -2", "Intersection: [-2, -3]"},
        {"Hashing/ArrayIntersection", "Boundary (empty)", "0\n3\n1 2 3", "Intersection: []"},
        {"Hashing/ArrayIntersection", "Boundary (no common)", "1\n1\n1\n2", "Intersection: []"},
        {"Hashing/UnsortedTwoSum", "Normal", "4\n11 2 15 7\n9", "Indices: 1 3"},
        {"Hashing/UnsortedTwoSum", "Normal (negatives)", "3\n-4 10 -6\n-10", "Indices: 0 2"},
        {"Hashing/UnsortedTwoSum", "Normal (duplicates)", "2\n3 3\n6", "Indices: 0 1"},
        {"Hashing/UnsortedTwoSum", "Boundary (no self pair)", "1\n3\n6", "No pair found"},
        {"Hashing/UnsortedTwoSum", "Boundary (empty)", "0\n0", "No pair found"},
        {"Sorting/BubbleSort", "Normal", "5\n5 1 4 2 8", "Sorted: [1, 2, 4, 5, 8]"},
        {"Sorting/BubbleSort", "Normal (negatives, duplicates)", "5\n3 -1 3 0 -7", "Sorted: [-7, -1, 0, 3, 3]"},
        {"Sorting/BubbleSort", "Boundary (empty)", "0", "Sorted: []"},
        {"Sorting/BubbleSort", "Boundary (single)", "1\n9", "Sorted: [9]"},
        {"Sorting/SelectionSort", "Normal", "5\n64 25 12 22 11", "Sorted: [11, 12, 22, 25, 64]"},
        {"Sorting/SelectionSort", "Normal (negatives, duplicates)", "4\n-2 5 -2 0", "Sorted: [-2, -2, 0, 5]"},
        {"Sorting/SelectionSort", "Boundary (empty)", "0", "Sorted: []"},
        {"Sorting/SelectionSort", "Boundary (single)", "1\n-3", "Sorted: [-3]"},
        {"Sorting/SortNearlySorted", "Normal", "7\n6 5 3 2 8 10 9\n3",
            "Baseline: [2, 3, 5, 6, 8, 9, 10]\nImproved: [2, 3, 5, 6, 8, 9, 10]\nMatch: true"},
        {"Sorting/SortNearlySorted", "Normal (negatives, duplicates)", "5\n-1 -3 -1 2 2\n1",
            "Baseline: [-3, -1, -1, 2, 2]\nImproved: [-3, -1, -1, 2, 2]\nMatch: true"},
        {"Sorting/SortNearlySorted", "Boundary (empty)", "0\n2", "Baseline: []\nImproved: []\nMatch: true"},
        {"Sorting/SortNearlySorted", "Boundary (k = 0)", "3\n1 2 3\n0",
            "Baseline: [1, 2, 3]\nImproved: [1, 2, 3]\nMatch: true"},
        {"Sorting/SortNearlySorted", "Invalid (k too small)", "3\n3 2 1\n1", "Input is not nearly sorted for k = 1"},
    };

    static Path out;

    public static void main(String[] args) throws Exception {
        out = Files.createTempDirectory("week02");
        for (String name : new String[] {"Hashing/FindDuplicates", "Hashing/FirstNonRepeatingCharacter",
                "Hashing/GroupAnagrams", "Hashing/ArrayIntersection", "Hashing/UnsortedTwoSum",
                "Sorting/BubbleSort", "Sorting/SelectionSort", "Sorting/SortNearlySorted"}) {
            int code = ToolProvider.getSystemJavaCompiler().run(null, null, null,
                    "-source", "17", "-target", "17", "-Xlint:-options", "-d", out.toString(), name + ".java");
            if (code != 0) {
                System.out.println("Compilation failed: " + name);
                System.exit(1);
            }
        }

        StringBuilder report = new StringBuilder("# Test Results\n\nGenerated by `tests/RunTests.java` on Java "
                + System.getProperty("java.version") + " (Java 17 source and target).\n\n"
                + "| # | Program | Type | Input | Expected | Actual | Status |\n|---|---|---|---|---|---|---|\n");
        int passed = 0;
        for (int i = 0; i < CASES.length; i++) {
            String[] c = CASES[i];
            String actual = run(c[0], c[2]);
            boolean ok = actual.equals(c[3]);
            if (ok) passed++;
            System.out.println((ok ? "PASS " : "FAIL ") + c[0] + " - " + c[1]);
            System.out.println("  expected: " + oneLine(c[3]) + "\n  actual:   " + oneLine(actual));
            report.append("| ").append(i + 1).append(" | ").append(c[0]).append(" | ").append(c[1])
                    .append(" | ").append(oneLine(c[2])).append(" | ").append(oneLine(c[3]))
                    .append(" | ").append(oneLine(actual)).append(" | ").append(ok ? "PASS" : "FAIL").append(" |\n");
        }

        // Random comparisons of baseline and improved solutions (fixed seed, repeatable)
        Random random = new Random(42);
        int anagramOk = 0;
        int nearlyOk = 0;
        for (int t = 0; t < 30; t++) {
            int n = random.nextInt(9);
            StringBuilder words = new StringBuilder(String.valueOf(n));
            for (int i = 0; i < n; i++) {
                words.append('\n');
                for (int len = random.nextInt(4); len > 0; len--) {
                    words.append((char) ('a' + random.nextInt(3)));
                }
            }
            if (run("Hashing/GroupAnagrams", words + "\n").endsWith("Match: true")) anagramOk++;

            // Shuffle inside blocks of size k + 1, so no element moves more than k places
            int size = random.nextInt(15);
            int k = random.nextInt(4);
            List<Integer> values = new ArrayList<>();
            for (int i = 0; i < size; i++) values.add(random.nextInt(11) - 5);
            values.sort(null);
            for (int start = 0; start < size; start += k + 1) {
                java.util.Collections.shuffle(values.subList(start, Math.min(size, start + k + 1)), random);
            }
            String input = size + "\n" + values.stream().map(String::valueOf).collect(Collectors.joining(" ")) + "\n" + k;
            if (run("Sorting/SortNearlySorted", input).endsWith("Match: true")) nearlyOk++;
        }

        String summary = "Fixed cases passed: " + passed + "/" + CASES.length
                + "\nRandom anagram comparisons matched: " + anagramOk + "/30"
                + "\nRandom nearly sorted comparisons matched: " + nearlyOk + "/30";
        report.append("\n## Summary\n\n").append(summary.replace("\n", "  \n")).append('\n');
        Files.writeString(Path.of("TEST_RESULTS.md"), report);
        System.out.println(summary);
        if (passed != CASES.length || anagramOk != 30 || nearlyOk != 30) System.exit(1);
    }

    static String run(String program, String input) throws IOException, InterruptedException {
        Path in = Files.writeString(out.resolve("input.txt"), input + "\n");
        String java = Path.of(System.getProperty("java.home"), "bin", "java").toString();
        Process process = new ProcessBuilder(java, "-cp", out.toString(), program.substring(program.indexOf('/') + 1))
                .redirectInput(in.toFile()).redirectErrorStream(true).start();
        String output = new String(process.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
        int exit = process.waitFor();
        // Drop the input prompts, which all start with "Enter"
        String result = output.lines().filter(line -> !line.startsWith("Enter"))
                .collect(Collectors.joining("\n"));
        return exit == 0 ? result : "ERROR: " + result;
    }

    static String oneLine(String text) {
        return text.isEmpty() ? "(empty line)" : text.replace("\n", " / ");
    }
}
