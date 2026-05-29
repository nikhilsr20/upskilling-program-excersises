import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter first number: ");
        double first = scanner.nextDouble();
        System.out.print("Enter second number: ");
        double second = scanner.nextDouble();
        System.out.print("Choose operation (+, -, *, /): ");
        char operation = scanner.next().charAt(0);

        switch (operation) {
            case '+' -> System.out.println("Result: " + (first + second));
            case '-' -> System.out.println("Result: " + (first - second));
            case '*' -> System.out.println("Result: " + (first * second));
            case '/' -> {
                if (second == 0) {
                    System.out.println("Division by zero is not allowed.");
                } else {
                    System.out.println("Result: " + (first / second));
                }
            }
            default -> System.out.println("Invalid operation.");
        }
    }
}
