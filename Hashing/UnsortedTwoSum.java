// 02.1.5 Find two different positions whose values add to the target.
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class UnsortedTwoSum {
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

    // Returns {earlierIndex, laterIndex}, or null if no pair exists.
    static int[] twoSum(int[] numbers, long target) {
        Map<Long, Integer> seen = new HashMap<>(); // value -> index
        for (int i = 0; i < numbers.length; i++) {
            long needed = target - numbers[i]; // long avoids overflow
            // Check before storing, so an element is never paired with itself
            if (seen.containsKey(needed)) {
                return new int[] {seen.get(needed), i};
            }
            seen.put((long) numbers[i], i);
        }
        return null;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numbers = readArray(sc);
        if (numbers == null) {
            System.out.println("Invalid size");
            return;
        }
        System.out.println("Enter the target:");
        long target = sc.nextLong();
        int[] pair = twoSum(numbers, target);
        if (pair == null) {
            System.out.println("No pair found");
        } else {
            System.out.println("Indices: " + pair[0] + " " + pair[1]);
        }
    }
}
