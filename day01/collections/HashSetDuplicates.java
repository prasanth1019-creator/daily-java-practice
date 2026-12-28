package day01.collections;

import java.util.HashSet;
import java.util.Set;

/**
 * Day 1: HashSet duplicate finder.
 * A Set stores unique values only. HashSet add/contains is O(1) average,
 * and add() returns false when the value already exists - perfect for
 * finding duplicates in one pass.
 */
public class HashSetDuplicates {
    public static void main(String[] args) {
        int[] numbers = {4, 7, 4, 9, 7, 2, 9, 9};
        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicates = new HashSet<>();
        for (int n : numbers) {
            if (!seen.add(n)) {
                duplicates.add(n);
            }
        }
        System.out.println("Unique: " + seen);
        System.out.println("Duplicates: " + duplicates);
        // Note: HashSet does not keep insertion order.
        // Use LinkedHashSet for order, TreeSet for sorted order.
    }
}
