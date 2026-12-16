### TOPIC 6 — LinkedHashMap 
### Part 1: LinkedHashMap Fundamentals
1. What is LinkedHashMap?
Definition:
LinkedHashMap is a class in Java that stores data in key-value pairs and maintains the insertion order of its entries.

It is part of the Java Collections Framework and extends HashMap.

Simple meaning:
HashMap stores key-value pairs without guaranteeing their order, whereas LinkedHashMap maintains the order in which entries were inserted.
2. HashMap vs LinkedHashMap
Feature	HashMap	LinkedHashMap
Data storage	Key-value pairs	Key-value pairs
Insertion order	Not guaranteed	Maintained
Duplicate keys	Not allowed	Not allowed
Duplicate values	Allowed	Allowed
Null key	One allowed	One allowed
Performance	Generally faster	Slightly more overhead
Internal structure	Hash table	Hash table + linked list
3. Internal Working of LinkedHashMap
LinkedHashMap uses two structures:
1. Hash Table: Helps find entries quickly using hashing.
2. Doubly Linked List: Maintains the order of entries.
Conceptual diagram:
Hash Table
    |
    v
  [10] ----> Abdullah
  [20] ----> Ali
  [30] ----> Sara


Doubly Linked List

Abdullah <----> Ali <----> Sara
   First                  Last

The hash table helps with fast lookup, while the linked list maintains the order.
4. Practical Example — LinkedHashMap

Notice that the insertion order is maintained.
Part 2: Insertion Order vs Access Order
LinkedHashMap supports two ordering modes.
A. Insertion Order
By default, LinkedHashMap maintains the order in which entries were inserted.
LinkedHashMap<Integer, String> map = new LinkedHashMap<>();

map.put(1, "Apple");
map.put(2, "Banana");
map.put(3, "Mango");

System.out.println(map);

Output:
{1=Apple, 2=Banana, 3=Mango}

B. Access Order
LinkedHashMap can also maintain entries based on their access order.

When an entry is accessed using get(), it moves to the end of the linked list.

Example:
import java.util.LinkedHashMap;

public class AccessOrderPractice {

    public static void main(String[] args) {

        LinkedHashMap<Integer, String> map =
                new LinkedHashMap<>(16, 0.75f, true);

        map.put(1, "Apple");
        map.put(2, "Banana");
        map.put(3, "Mango");

        System.out.println("Before Access: " + map);

        map.get(1);

        System.out.println("After Access: " + map);
    }
}

Output:
Before Access: {1=Apple, 2=Banana, 3=Mango}

After Access: {2=Banana, 3=Mango, 1=Apple}

Understand this constructor:
new LinkedHashMap<>(16, 0.75f, true);

Parameter	Meaning
16	Initial capacity
0.75f	Load factor
true	Enable access-order mode
Important:
- false = Insertion order (default).
- true = Access order.