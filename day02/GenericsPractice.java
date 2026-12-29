package day02;

import java.util.Arrays;

/** Day 2: Generics - type-safe Box and a generic swap method. */
public class GenericsPractice {
    static class Box<T> {
        private T value;
        void set(T value) { this.value = value; }
        T get() { return value; }
    }
    static <T> void swap(T[] array, int i, int j) {
        T temp = array[i]; array[i] = array[j]; array[j] = temp;
    }
    public static void main(String[] args) {
        Box<String> name = new Box<>(); name.set("Java");
        Box<Integer> score = new Box<>(); score.set(95);
        System.out.println(name.get() + " score: " + score.get());
        String[] words = {"first", "second"};
        swap(words, 0, 1);
        System.out.println(Arrays.toString(words));
    }
}
