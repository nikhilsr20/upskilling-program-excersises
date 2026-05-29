import java.util.HashMap;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HashMap<Integer, String> students = new HashMap<>();

        System.out.print("How many students do you want to add? ");
        int count = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < count; i++) {
            System.out.print("Enter student id: ");
            int id = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Enter student name: ");
            students.put(id, scanner.nextLine());
        }

        System.out.print("Enter id to search: ");
        int searchId = scanner.nextInt();
        System.out.println("Student name: " + students.getOrDefault(searchId, "Not found"));
    }
}
