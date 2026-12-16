import java.util.LinkedHashMap;

public class LinkedHashMapPractice {

    public static void main(String[] args) {

        LinkedHashMap<Integer, String> students = new LinkedHashMap<>();
        LinkedHashMap<Integer, String> map = new LinkedHashMap<>( 16,0.75f,true);
        students.put(101, "Abdullah");
        students.put(102, "Ali");
        students.put(103, "Sara");
        students.put(104, "David");

        System.out.println(students);

        System.out.println("Student with ID 102: " + students.get(102));

        students.remove(103);

        System.out.println("After removing Sara: " + students);

        map.put(1, "Apple");
        map.put(2, "Banana");
        map.put(3, "Mango");

        System.out.println(map);


        System.out.println("Before Access: " + map);

        map.get(1);

        System.out.println("After Access: " + map);
    }
}