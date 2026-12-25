// 02.2.2 Selection sort.
import java.util.Arrays;
import java.util.Scanner;

public class SelectionSort {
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

    static void selectionSort(int[] numbers) {
        for (int start = 0; start < numbers.length - 1; start++) {
            int smallest = start;
            for (int i = start + 1; i < numbers.length; i++) {
                if (numbers[i] < numbers[smallest]) {
                    smallest = i;
                }
            }
            int temp = numbers[start];
            numbers[start] = numbers[smallest];
            numbers[smallest] = temp;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numbers = readArray(sc);
        if (numbers == null) {
            System.out.println("Invalid size");
            return;
        }
        selectionSort(numbers);
        System.out.println("Sorted: " + Arrays.toString(numbers));
    }
}
