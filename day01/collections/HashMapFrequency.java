package day01.collections;

import java.util.HashMap;
import java.util.Map;

/**
 * Day 1: HashMap frequency counter.
 * HashMap stores key-value pairs; average get/put is O(1).
 * Classic interview pattern: count how often each value appears.
 */
public class HashMapFrequency {
    public static void main(String[] args) {
        String[] words = {"java", "spring", "java", "sql", "spring", "java"};
        Map<String, Integer> count = new HashMap<>();
        for (String word : words) {
            count.put(word, count.getOrDefault(word, 0) + 1);
        }
        System.out.println(count); // {java=3, spring=2, sql=1}
        // Find the most frequent word.
        String top = null;
        int best = 0;
        for (Map.Entry<String, Integer> e : count.entrySet()) {
            if (e.getValue() > best) {
                best = e.getValue();
                top = e.getKey();
            }
        }
        System.out.println("Most frequent: " + top + " (" + best + " times)");
    }
}
