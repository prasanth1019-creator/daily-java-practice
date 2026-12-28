package day01.collections;

import java.util.ArrayList;
import java.util.List;

/**
 * Day 1: ArrayList basics.
 * Resizable array: get by index is O(1), add at end is amortized O(1),
 * insert in the middle is O(n) because later elements shift right.
 */
public class ArrayListBasics {
    public static void main(String[] args) {
        List<String> skills = new ArrayList<>();
        skills.add("Java");
        skills.add("Spring MVC");
        skills.add("REST APIs");
        skills.add(1, "SQL");
        System.out.println("Skills: " + skills);
        System.out.println("First: " + skills.get(0));
        System.out.println("Contains Java? " + skills.contains("Java"));
        skills.remove("SQL");
        System.out.println("After remove: " + skills + " size=" + skills.size());
        // Interview point: declare as List, instantiate as ArrayList.
        for (String skill : skills) {
            System.out.println("- " + skill);
        }
    }
}
