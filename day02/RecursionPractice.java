package day02;

/** Day 2: Recursion - factorial and Fibonacci with base cases. */
public class RecursionPractice {
    static long factorial(int n) {
        if (n <= 1) return 1;
        return n * factorial(n - 1);
    }
    static int fibonacci(int n) {
        if (n <= 1) return n;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }
    public static void main(String[] args) {
        System.out.println("5! = " + factorial(5));
        System.out.print("Fibonacci: ");
        for (int i = 0; i < 8; i++) System.out.print(fibonacci(i) + " ");
        System.out.println();
    }
}
