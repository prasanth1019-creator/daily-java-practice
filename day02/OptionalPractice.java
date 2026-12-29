package day02;

import java.util.Map;
import java.util.Optional;

/** Day 2: Optional - avoid null checks with map, filter and orElse. */
public class OptionalPractice {
    public static void main(String[] args) {
        Map<Integer, String> users = Map.of(1, "Prasanth", 2, "Ananya");
        for (int id : new int[]{1, 3}) {
            String label = Optional.ofNullable(users.get(id))
                    .map(name -> "User: " + name.toUpperCase())
                    .orElse("User not found for id " + id);
            System.out.println(label);
        }
        Optional<String> empty = Optional.empty();
        System.out.println("Default: " + empty.orElse("guest"));
    }
}
