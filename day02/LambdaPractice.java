package day02;

import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

/** Day 2: Lambdas - Predicate and Function functional interfaces. */
public class LambdaPractice {
    public static void main(String[] args) {
        Predicate<Integer> isEven = n -> n % 2 == 0;
        Function<Integer, Integer> square = n -> n * n;
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);
        numbers.stream().filter(isEven).map(square)
               .forEach(n -> System.out.println("Even squared: " + n));
        System.out.println("Is 7 even? " + isEven.test(7));
    }
}
