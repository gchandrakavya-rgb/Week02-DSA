// 02.1.3 Group words made of the same letters (case-sensitive).
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class GroupAnagrams {
    // Baseline oracle: compare each word with every later unused word.
    static List<List<String>> groupBaseline(String[] words) {
        List<List<String>> groups = new ArrayList<>();
        boolean[] used = new boolean[words.length];
        for (int i = 0; i < words.length; i++) {
            if (used[i]) {
                continue;
            }
            List<String> group = new ArrayList<>();
            group.add(words[i]);
            for (int j = i + 1; j < words.length; j++) {
                if (!used[j] && isAnagram(words[i], words[j])) {
                    group.add(words[j]);
                    used[j] = true;
                }
            }
            groups.add(group);
        }
        return groups;
    }

    // Removes each letter of the first word from a copy of the second.
    static boolean isAnagram(String first, String second) {
        if (first.length() != second.length()) {
            return false;
        }
        StringBuilder remaining = new StringBuilder(second);
        for (int i = 0; i < first.length(); i++) {
            int position = remaining.indexOf(String.valueOf(first.charAt(i)));
            if (position == -1) {
                return false;
            }
            remaining.deleteCharAt(position);
        }
        return true;
    }

    // Improved: anagrams have the same sorted letters, so use that as the key.
    static List<List<String>> groupWithHashMap(String[] words) {
        Map<String, List<String>> groups = new LinkedHashMap<>();
        for (String word : words) {
            char[] letters = word.toCharArray();
            Arrays.sort(letters);
            String key = new String(letters);
            if (!groups.containsKey(key)) {
                groups.put(key, new ArrayList<>());
            }
            groups.get(key).add(word);
        }
        return new ArrayList<>(groups.values());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of words, then one word per line:");
        int n = Integer.parseInt(sc.nextLine().trim());
        if (n < 0) {
            System.out.println("Invalid size");
            return;
        }
        String[] words = new String[n];
        for (int i = 0; i < n; i++) {
            words[i] = sc.nextLine().trim();
        }
        List<List<String>> baseline = groupBaseline(words);
        List<List<String>> improved = groupWithHashMap(words);
        System.out.println("Baseline: " + baseline);
        System.out.println("Improved: " + improved);
        System.out.println("Match: " + baseline.equals(improved));
    }
}
