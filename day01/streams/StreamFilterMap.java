package day01.streams;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Day 1: Streams with filter and map.
 * filter keeps matching elements, map transforms each element,
 * collect gathers the result. Lambdas keep the code short.
 */
public class StreamFilterMap {
    public static void main(String[] args) {
        List<Integer> prices = List.of(99, 250, 499, 120, 999, 75);
        // Keep prices above 100, apply 10% discount, collect as list.
        List<Double> discounted = prices.stream()
                .filter(p -> p > 100)
                .map(p -> p * 0.9)
                .collect(Collectors.toList());
        System.out.println("Discounted: " + discounted);
        long count = prices.stream().filter(p -> p > 100).count();
        int total = prices.stream().mapToInt(Integer::intValue).sum();
        System.out.println("Above 100: " + count + ", total = " + total);
    }
}
