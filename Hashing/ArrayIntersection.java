// 02.1.4 Unique values present in both arrays, in first-array order.
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class ArrayIntersection {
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

    static Set<Integer> intersection(int[] first, int[] second) {
        Set<Integer> inSecond = new HashSet<>();
        for (int number : second) {
            inSecond.add(number);
        }
        Set<Integer> common = new LinkedHashSet<>(); // no repeats, keeps order
        for (int number : first) {
            if (inSecond.contains(number)) {
                common.add(number);
            }
        }
        return common;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] first = readArray(sc);
        int[] second = first == null ? null : readArray(sc);
        if (first == null || second == null) {
            System.out.println("Invalid size");
            return;
        }
        System.out.println("Intersection: " + intersection(first, second));
    }
}
