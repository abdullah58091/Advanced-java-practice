import java.util.Comparator;
import java.util.PriorityQueue;

public class PriorityQueuePractice {

    public static void main(String[] args) {

        PriorityQueue<Integer> queue = new PriorityQueue<>();
        PriorityQueue<Integer> maxHeap =new PriorityQueue<>(Comparator.reverseOrder());

        queue.offer(50);
        queue.offer(10);
        queue.offer(40);
        queue.offer(20);
        queue.offer(30);

        System.out.println("Priority Queue: " + queue);

        System.out.println("Highest Priority: " + queue.peek());

        System.out.println("Removed Element: " + queue.poll());

        System.out.println("After Removal: " + queue);

        System.out.println("New Highest Priority: " + queue.peek());

      // Max Heap
         maxHeap.offer(50);
         maxHeap.offer(10);
          maxHeap.offer(40);
maxHeap.offer(20);
maxHeap.offer(30);

System.out.println("Max Heap: " + maxHeap);

System.out.println("Max Element: " + maxHeap.peek());

System.out.println("Removed Element: " + maxHeap.poll());

       System.out.println("New Max Element: " + maxHeap.peek());
    }
}