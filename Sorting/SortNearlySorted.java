// 02.2.3 Sort data where each element is at most k places from its sorted position.
import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.Scanner;

public class SortNearlySorted {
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

    // True if the data really is k-sorted: every element more than k places
    // to the left of position i must be <= numbers[i].
    static boolean isNearlySorted(int[] numbers, int k) {
        int largestFarLeft = Integer.MIN_VALUE;
        for (int i = 0; i < numbers.length; i++) {
            if (i > k) {
                largestFarLeft = Math.max(largestFarLeft, numbers[i - k - 1]);
            }
            if (numbers[i] < largestFarLeft) {
                return false;
            }
        }
        return true;
    }

    // Baseline oracle: a simple selection sort on a copy.
    static int[] sortBaseline(int[] numbers) {
        int[] result = numbers.clone();
        for (int start = 0; start < result.length; start++) {
            for (int i = start + 1; i < result.length; i++) {
                if (result[i] < result[start]) {
                    int temp = result[start];
                    result[start] = result[i];
                    result[i] = temp;
                }
            }
        }
        return result;
    }

    // Improved: a min-heap holding at most k + 1 candidates.
    static int[] sortWithHeap(int[] numbers, int k) {
        PriorityQueue<Integer> heap = new PriorityQueue<>();
        int[] result = new int[numbers.length];
        int write = 0;
        for (int number : numbers) {
            heap.add(number);
            if (heap.size() > k) {
                result[write++] = heap.poll();
            }
        }
        while (!heap.isEmpty()) {
            result[write++] = heap.poll();
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numbers = readArray(sc);
        if (numbers == null) {
            System.out.println("Invalid size");
            return;
        }
        System.out.println("Enter k:");
        int k = sc.nextInt();
        if (k < 0) {
            System.out.println("Invalid k");
            return;
        }
        if (!isNearlySorted(numbers, k)) {
            System.out.println("Input is not nearly sorted for k = " + k);
            return;
        }
        int[] baseline = sortBaseline(numbers);
        int[] improved = sortWithHeap(numbers, k);
        System.out.println("Baseline: " + Arrays.toString(baseline));
        System.out.println("Improved: " + Arrays.toString(improved));
        System.out.println("Match: " + Arrays.equals(baseline, improved));
    }
}
