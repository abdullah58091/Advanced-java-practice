import java.util.ArrayList;
import java.util.Collections;
public record CollectionsPractice() {
    
    public static void main (String[] args){

        ArrayList<Integer> num = new ArrayList<>();
        num.add(10);
        num.add(90);
        num.add(40);
        num.add(50);
        num.add(30);
        num.add(20);
        num.add(60);
        num.add(70);
        num.add(100);
        num.add(80);
        num.add(100);
        System.out.println("Before sorting: " + num);
        Collections.sort(num);
        System.out.println("After sorting: " + num);
        Collections.sort(num, Collections.reverseOrder());
        System.out.println("After reverse sorting: " + num);
        Collections.reverse(num);
        System.out.println("After reversing: " + num);
         int index = Collections.binarySearch(num, 40);
        System.out.println("Element Found At Index: " + index);

        Collections.shuffle(num);
        System.out.println("After shuffling: " + num);
        Collections.min(num);
        System.out.println("Minimum Element: " + Collections.min(num));
        Collections.max(num);
        System.out.println("Maximum Element: " + Collections.max(num));
        Collections.frequency(num, 100);
        System.out.println("Frequency of 100: " + Collections.frequency(num, 100));


    }
}
