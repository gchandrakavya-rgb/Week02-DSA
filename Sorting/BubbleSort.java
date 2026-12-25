// 02.2.1 Bubble sort with early exit.
import java.util.Arrays;
import java.util.Scanner;

public class BubbleSort {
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

    static void bubbleSort(int[] numbers) {
        for (int end = numbers.length - 1; end > 0; end--) {
            boolean swapped = false;
            // The largest value in 0..end moves to position end
            for (int i = 0; i < end; i++) {
                if (numbers[i] > numbers[i + 1]) {
                    int temp = numbers[i];
                    numbers[i] = numbers[i + 1];
                    numbers[i + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) {
                break; // already sorted
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numbers = readArray(sc);
        if (numbers == null) {
            System.out.println("Invalid size");
            return;
        }
        bubbleSort(numbers);
        System.out.println("Sorted: " + Arrays.toString(numbers));
    }
}
