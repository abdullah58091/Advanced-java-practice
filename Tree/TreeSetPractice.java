import java.util.TreeSet;

public class TreeSetPractice {

    public static void main(String[] args) {

        TreeSet<Integer> numbers = new TreeSet<>();

        numbers.add(70);
        numbers.add(20);
        numbers.add(50);
        numbers.add(10);
        numbers.add(40);
        numbers.add(20);

        System.out.println(numbers);

        System.out.println("Contains 50: " + numbers.contains(50));

        numbers.remove(20);

        System.out.println("After removing 20: " + numbers);

        System.out.println("First Element: " + numbers.first());

        System.out.println("Last Element: " + numbers.last());

        System.out.println("Size: " + numbers.size());
    }
}