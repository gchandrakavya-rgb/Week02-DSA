// 02.1.1 Find values that appear more than once.
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class FindDuplicates {
    // Reads the size n, then n integers. Returns null if n is negative.
    static int[] readArray(Scanner sc) {
        System.out.println("Enter size, then the integers:");
        int n = sc.nextInt();
        if (n < 0) {
            return null;
        }
        int[] numbers = new int[n];
        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }
        return numbers;
    }

    static List<Integer> findDuplicates(int[] numbers) {
        // LinkedHashMap remembers the order in which values first appeared
        Map<Integer, Integer> counts = new LinkedHashMap<>();
        for (int number : numbers) {
            counts.put(number, counts.getOrDefault(number, 0) + 1);
        }
        List<Integer> duplicates = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : counts.entrySet()) {
            if (entry.getValue() > 1) {
                duplicates.add(entry.getKey());
            }
        }
        return duplicates;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numbers = readArray(sc);
        if (numbers == null) {
            System.out.println("Invalid size");
            return;
        }
        System.out.println("Duplicates: " + findDuplicates(numbers));
    }
}
