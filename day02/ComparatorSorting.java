package day02;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/** Day 2: Comparator - sort employees by salary desc, then name asc. */
public class ComparatorSorting {
    record Employee(String name, int salary) {}
    public static void main(String[] args) {
        List<Employee> staff = new ArrayList<>(List.of(
            new Employee("Meena", 70000), new Employee("Arun", 90000),
            new Employee("Divya", 70000), new Employee("Kiran", 85000)));
        staff.sort(Comparator.comparingInt(Employee::salary).reversed()
                             .thenComparing(Employee::name));
        staff.forEach(e -> System.out.println(e.name() + " - " + e.salary()));
    }
}
