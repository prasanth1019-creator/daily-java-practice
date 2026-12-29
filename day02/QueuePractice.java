package day02;

import java.util.ArrayDeque;
import java.util.Queue;

/** Day 2: Queue (FIFO) - offer, peek, poll for a ticket counter. */
public class QueuePractice {
    public static void main(String[] args) {
        Queue<String> tickets = new ArrayDeque<>();
        tickets.offer("Asha"); tickets.offer("Bala"); tickets.offer("Charan");
        System.out.println("Queue: " + tickets);
        System.out.println("Next (peek): " + tickets.peek());
        while (!tickets.isEmpty()) {
            System.out.println("Serving: " + tickets.poll());
        }
        System.out.println("Queue empty: " + tickets.isEmpty());
    }
}
