package day02;

import java.util.ArrayDeque;
import java.util.Deque;

/** Day 2: Stack (LIFO) with ArrayDeque - push, peek, pop; reverse a string. */
public class StackPractice {
    static String reverse(String text) {
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : text.toCharArray()) stack.push(c);
        StringBuilder out = new StringBuilder();
        while (!stack.isEmpty()) out.append(stack.pop());
        return out.toString();
    }
    public static void main(String[] args) {
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(10); stack.push(20); stack.push(30);
        System.out.println("Top (peek): " + stack.peek());
        System.out.println("Popped: " + stack.pop());
        System.out.println("Stack now: " + stack);
        System.out.println("Reverse of java: " + reverse("java"));
    }
}
