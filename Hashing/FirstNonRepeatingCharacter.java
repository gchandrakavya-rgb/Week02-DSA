// 02.1.2 Find the first character that occurs exactly once.
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class FirstNonRepeatingCharacter {
    // Returns the index of the first unique character, or -1 if there is none.
    static int firstUniqueIndex(String text) {
        Map<Character, Integer> counts = new HashMap<>();
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            counts.put(c, counts.getOrDefault(c, 0) + 1);
        }
        // Second pass goes left to right, so the first match is the answer
        for (int i = 0; i < text.length(); i++) {
            if (counts.get(text.charAt(i)) == 1) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a line of text:");
        String text = sc.hasNextLine() ? sc.nextLine() : "";
        int index = firstUniqueIndex(text);
        if (index == -1) {
            System.out.println("No non-repeating character");
        } else {
            System.out.println("Character: " + text.charAt(index) + ", Index: " + index);
        }
    }
}
