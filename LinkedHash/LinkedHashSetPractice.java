import java.util.LinkedHashSet;

public class LinkedHashSetPractice {

    public static void main(String[] args) {

        LinkedHashSet<Integer> names = new LinkedHashSet<>();

        names.add(10);
        names.add(20);
        names.add(30);
        names.add(40);
        names.add(20);
        names.add(50);

        System.out.println(names);

        System.out.println("Contains 30: " + names.contains(30));

        names.remove(20);

        System.out.println("After removing 20: " + names);

        System.out.println("Size: " + names.size());
    }
}