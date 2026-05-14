// Practice:
//Print all names
//Print names containing "J"
//Convert all names to uppercase
//Count names longer than 4 letter

import java.util.List;

public class StreamPractice {
    public static void main() {
        List<String> users = List.of("Alex", "John", "Mary", "Jane");

        System.out.println("Print all names");
        users.stream()
                .forEach(user -> System.out.println(user));

        System.out.println(" ");
        System.out.println("Print names containing J");
        users.stream()
                .filter(user -> user.contains("J"))
                .forEach(user -> System.out.println(user));

        System.out.println(" ");
        System.out.println("Convert all names to uppercase");
        List<String> convertToUpperCase = users.stream()
                .map(user -> user.toUpperCase())
                .toList();

        System.out.println(convertToUpperCase);

        System.out.println(" ");
        System.out.println("Count names longer than 4 letter");
        long count = users.stream()
                .filter(user -> user.length() > 4)
                .count();

        System.out.println(count);

    }
}
