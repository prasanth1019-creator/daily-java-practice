package day02;

/** Day 2: Exception handling - custom exception, try/catch/finally. */
public class ExceptionHandlingPractice {
    static class InsufficientBalanceException extends Exception {
        InsufficientBalanceException(String message) { super(message); }
    }
    static void withdraw(int balance, int amount) throws InsufficientBalanceException {
        if (amount > balance) throw new InsufficientBalanceException(
            "Cannot withdraw " + amount + " from balance " + balance);
        System.out.println("Withdrawn " + amount + ", remaining " + (balance - amount));
    }
    public static void main(String[] args) {
        try {
            withdraw(5000, 2000);
            withdraw(5000, 9000);
        } catch (InsufficientBalanceException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Transaction attempt finished.");
        }
    }
}
