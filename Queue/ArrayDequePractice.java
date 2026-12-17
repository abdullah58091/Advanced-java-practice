import java.util.ArrayDeque;
import java.util.Deque;

public class ArrayDequePractice {

    public static void main(String[] args) {

        Deque<Integer> deque = new ArrayDeque<>();

        deque.addFirst(20);
        deque.addFirst(10);

        deque.addLast(30);
        deque.addLast(40);

        System.out.println("Deque: " + deque);

        deque.removeFirst();

        System.out.println("After Removing First: " + deque);

        deque.removeLast();

        System.out.println("After Removing Last: " + deque);

        System.out.println("First Element: " + deque.peekFirst());

        System.out.println("Last Element: " + deque.peekLast());
    }
}