import java.util.HashSet;

public class HashSetPractice {

    public static void main(String[] args) {

        HashSet<Integer> numbers = new HashSet<>();
        HashSet<String> names = new HashSet<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(10);
        numbers.add(20);
        System.out.println("HashSet of numbers: " + numbers);
        System.out.println(numbers.add(10));
        System.out.println(numbers.add(20));
        System.out.println(numbers.add(10));
        System.out.println(numbers.add(20));
        System.out.println(numbers.add(10));
        System.out.println(numbers.add(20));
        System.out.println("HashSet of names: " + names);
        names.add("Abdullah");
        names.add("Ali");
        names.add("Sara");
        System.out.println("HashSet of names: " + names);

        System.out.println(numbers);
    }
}