// StreamsDemo.java — lambdas, functional interfaces, stream pipelines, Optional.
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class StreamsDemo {
    record Person(String name, int age, String dept) {}

    public static void main(String[] args) {
        // lambdas & functional interfaces
        Function<Integer, Integer> square = x -> x * x;
        Predicate<String> nonEmpty = s -> !s.isEmpty();
        System.out.println("square(6)=" + square.apply(6) + ", nonEmpty(\"\")=" + nonEmpty.test(""));

        var people = List.of(
            new Person("Ana", 30, "eng"),
            new Person("Bob", 17, "eng"),
            new Person("Cy", 25, "sales"));

        // pipeline: filter -> map -> sort -> collect
        List<String> adults = people.stream()
            .filter(p -> p.age() >= 18)
            .map(Person::name)
            .sorted()
            .toList();
        System.out.println("adults: " + adults);

        // grouping
        Map<String, List<Person>> byDept =
            people.stream().collect(Collectors.groupingBy(Person::dept));
        System.out.println("depts: " + byDept.keySet());

        // numeric stream
        int totalAge = people.stream().mapToInt(Person::age).sum();
        System.out.println("total age: " + totalAge);

        // Optional (≈ std::optional) — avoid null
        Optional<Person> oldest = people.stream().max(Comparator.comparingInt(Person::age));
        System.out.println("oldest: " + oldest.map(Person::name).orElse("none"));
    }
}
