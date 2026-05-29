import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int secretNumber = new Random().nextInt(100) + 1;
        int guess;

        System.out.println("Guess a number between 1 and 100.");
        do {
            System.out.print("Enter guess: ");
            guess = scanner.nextInt();
            if (guess > secretNumber) {
                System.out.println("Too high.");
            } else if (guess < secretNumber) {
                System.out.println("Too low.");
            } else {
                System.out.println("Correct!");
            }
        } while (guess != secretNumber);
    }
}
