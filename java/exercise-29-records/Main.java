import java.util.List;

record Person(String name, int age) {
}

public class Main {
    public static void main(String[] args) {
        List<Person> people = List.of(
                new Person("Alice", 22),
                new Person("Bob", 17),
                new Person("Charlie", 30)
        );

        people.forEach(System.out::println);
        System.out.println("Adults:");
        people.stream()
                .filter(person -> person.age() >= 18)
                .forEach(System.out::println);
    }
}
