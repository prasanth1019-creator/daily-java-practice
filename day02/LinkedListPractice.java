package day02;

import java.util.LinkedList;

/** Day 2: LinkedList as a deque - addFirst/addLast, peek and poll. */
public class LinkedListPractice {
    public static void main(String[] args) {
        LinkedList<String> tasks = new LinkedList<>();
        tasks.addLast("write code");
        tasks.addFirst("plan tasks");
        tasks.addLast("review code");
        System.out.println("Tasks: " + tasks);
        System.out.println("First (peek): " + tasks.peekFirst());
        System.out.println("Removed first (poll): " + tasks.pollFirst());
        System.out.println("Remaining: " + tasks);
    }
}
