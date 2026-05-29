import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>(List.of("Charlie", "Alice", "Ethan", "Bob"));
        Collections.sort(names, (first, second) -> first.compareToIgnoreCase(second));
        System.out.println(names);
    }
}
