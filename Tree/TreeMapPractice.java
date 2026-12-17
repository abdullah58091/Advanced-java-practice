import java .util.TreeMap;

public class TreeMapPractice {

    public static void main(String[] args) {

        TreeMap<Integer, String> students = new TreeMap<>();
        TreeMap<Integer, String> map = new TreeMap<>();
        students.put(101, "Abdullah");
        students.put(102, "Ali");
        students.put(103, "Sara");
        students.put(104, "David");

        map.put(30, "Mango");
        map.put(10, "Apple");
        map.put(20, "Banana");


        System.out.println(students);

        System.out.println("Student with ID 102: " + students.get(102));

        students.remove(102);

        System.out.println("After removing 102: " + students);
        System.out.println("First Entry: " + students.firstEntry());
        System.out.println("Last Entry: " + students.lastEntry());
      

         System.out.println("Natural Order: " + map);
         System.out.println("Descending Order: " +  map.descendingMap());
    }
}