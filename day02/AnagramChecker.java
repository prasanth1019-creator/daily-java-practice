package day02;

import java.util.Arrays;

/** Day 2: Anagram check using a character frequency array - O(n). */
public class AnagramChecker {
    static boolean isAnagram(String a, String b) {
        a = a.toLowerCase().replace(" ", "");
        b = b.toLowerCase().replace(" ", "");
        if (a.length() != b.length()) return false;
        int[] freq = new int[26];
        for (int i = 0; i < a.length(); i++) {
            freq[a.charAt(i) - 'a']++;
            freq[b.charAt(i) - 'a']--;
        }
        return Arrays.stream(freq).allMatch(count -> count == 0);
    }
    public static void main(String[] args) {
        System.out.println("listen / silent: " + isAnagram("listen", "silent"));
        System.out.println("java / javascript: " + isAnagram("java", "javascript"));
        System.out.println("dormitory / dirty room: " + isAnagram("dormitory", "dirty room"));
    }
}
