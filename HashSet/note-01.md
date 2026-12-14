PHASE 1 — Collections Framework
Topic 5: HashSet ⭐⭐⭐
HashSet Java interviews ke liye important hai, especially when working with unique data, duplicate removal, and hashing.
Today's Learning Roadmap
No.	Topic	Status
1	HashSet Fundamentals	Starting
2	Internal Working	Pending
3	Hashing	Pending
4	Duplicate Prevention	Pending
5	HashSet vs HashMap	Pending
6	Practical Coding	Pending


1. What is HashSet in Java?
Definition
A HashSet is a class in the Java Collections Framework that stores unique elements and does not allow duplicate values.

It implements the Set interface and uses hashing internally to store elements.
Package
import java.util.HashSet;

Syntax
HashSet<Integer> numbers = new HashSet<>();

Example
import java.util.HashSet;

public class HashSetPractice {

    public static void main(String[] args) {

        HashSet<Integer> numbers = new HashSet<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(10);
        numbers.add(20);

        System.out.println(numbers);
    }
}

Output
[10, 20, 30]

Notice: We inserted 10 and 20 twice, but HashSet stored each value only once.
Important Features
1. Stores unique elements.
2. Does not allow duplicate elements.
3. Does not guarantee insertion order.
4. Allows one null element.
5. Uses hashing internally.
6. Provides average O(1) time complexity for basic operations under normal conditions.
7. Is not synchronized by default.
2. Internal Working of HashSet
This is the most important concept.

Interview Question: How does HashSet work internally?
Answer
HashSet internally uses a HashMap to store its elements.

Whenever we add an element to HashSet, that element is stored as a key in the internal HashMap.

A constant dummy object is used as the value.

Let's understand with an example.
HashSet<Integer> numbers = new HashSet<>();

numbers.add(10);
numbers.add(20);
numbers.add(30);

Conceptually, the internal HashMap looks like this:
             HashSet
                |
                v
             HashMap
                |
       +--------+--------+
       |        |        |
       v        v        v

     Key=10   Key=20   Key=30
     Value=P  Value=P  Value=P

Here, P represents the same internal dummy object used as the value.
Important Point
HashSet stores elements as keys in HashMap.

Conceptually:
map.put(element, PRESENT);

This is an implementation detail of Java's HashSet.

Remember:
- HashSet internally uses HashMap.
- HashSet elements become HashMap keys.
- A dummy object is used as the value.
3. Hashing in HashSet
Definition
Hashing is a technique that converts an element into a hash value to determine where that element should be stored in the internal HashMap.

HashSet uses the element's hashCode() method for hashing.
Example
HashSet<Integer> numbers = new HashSet<>();

numbers.add(10);
numbers.add(20);
numbers.add(30);

Conceptual process:
       Element: 10
            |
            v
       hashCode()
            |
            v
       Hash Value
            |
            v
       Bucket Index
            |
            v
       Store Element

The same process happens when retrieving or checking an element.

For example:
numbers.contains(20);

HashSet uses hashing to locate the appropriate bucket and then checks the element.
Important Methods
Method	Purpose
hashCode()	Generates an object's hash code
equals()	Checks logical equality
add()	Adds a unique element
contains()	Checks whether an element exists


4. How Does HashSet Prevent Duplicates?
This is the most important feature of HashSet.
Definition
HashSet prevents duplicate elements by using the hashCode() and equals() methods.

Let's understand step by step.

Suppose:
HashSet<Integer> numbers = new HashSet<>();

numbers.add(10);
numbers.add(20);
numbers.add(10);

When we execute:
numbers.add(10);

Java performs these conceptual steps:
1. Calculates the hash code of the element.
2. Determines the appropriate bucket.
3. Checks whether the bucket already contains an equivalent element.
4. Uses equals() to check equality.
5. If the element already exists, it does not insert another copy.
Diagram
          add(10)
             |
             v
         Calculate Hash
             |
             v
         Find Bucket
             |
             v
      Check Existing Element
             |
        +----+----+
        |         |
      Exists   Not Exists
        |         |
        v         v
    Ignore     Insert
    Duplicate  Element

Practical Example
import java.util.HashSet;

public class DuplicatePractice {

    public static void main(String[] args) {

        HashSet<Integer> numbers = new HashSet<>();

        System.out.println(numbers.add(10));
        System.out.println(numbers.add(20));
        System.out.println(numbers.add(10));

        System.out.println(numbers);
    }
}

Output
true
true
false
[10, 20]

Why does add() return false?
The add() method returns:
- true — if the element was successfully added.
- false — if the element already existed.
This is an important interview concept.
5. Collision Handling in HashSet
You already studied collision in HashMap.

HashSet uses HashMap internally, so it handles collisions through the same mechanism.

Suppose two different elements produce the same bucket index.
             HashSet
                |
                v
             Bucket 2
                |
          +-----+-----+
          |           |
          v           v
        Element A   Element B

HashSet checks equality using equals().

Remember:
- Same hash code does not necessarily mean two objects are equal.
- Different objects can have the same hash code.
- equals() determines whether they are logically equal.
6. HashSet vs HashMap
This is an important interview and examination question.
Feature	HashSet	HashMap
Interface	Set	Map
Storage	Elements	Key-value pairs
Duplicate elements	Not allowed	Keys cannot be duplicated
Duplicate values	Not applicable	Allowed
Internal working	Uses HashMap	Uses hashing
Null support	One null element	One null key, multiple null values
Main method	add()	put()
Retrieval	contains()	get()
Removal	remove()	remove()


Example: HashSet
HashSet<String> names = new HashSet<>();

names.add("Abdullah");
names.add("Ali");
names.add("Sara");

Stores:
[Abdullah, Ali, Sara]

Example: HashMap
HashMap<Integer, String> students = new HashMap<>();

students.put(101, "Abdullah");
students.put(102, "Ali");
students.put(103, "Sara");

Stores:
101 = Abdullah
102 = Ali
103 = Sara

When Should You Use HashSet?
Use HashSet when:
- You want to store unique elements.
- You want to prevent duplicates.
- You frequently check whether an element exists.
- You want to remove duplicate values from a collection.
When Should You Use HashMap?
Use HashMap when:
- You want to store key-value pairs.
- You want to retrieve values using keys.
- You need to maintain a mapping between two pieces of information.
7. Time Complexity of HashSet
Operation	Average Case	Worst Case
add()	O(1)	O(n)
remove()	O(1)	O(n)
contains()	O(1)	O(n)
size()	O(1)	O(1)


Interview Note: Modern Java HashMap-backed HashSet can use tree bins for heavily populated buckets. This can improve certain worst-case operations to O(log n).
8. Practical Exercise — Your Turn
Ab practical coding karte hain.

Create a Java file:

HashSetPractice.java
Task 1: Create HashSet
Create:
HashSet<Integer> numbers = new HashSet<>();

Task 2: Add Elements
Insert:
10, 20, 30, 40, 50

Task 3: Add Duplicates
Try inserting:
10, 20, 30

Check whether HashSet stores duplicates.
Task 4: Check Elements
Use contains() to check:
- Does 30 exist?
- Does 100 exist?
Task 5: Remove Element
Remove 40.
Task 6: Print Information
Print:
- Complete HashSet.
- Size of HashSet.
- Whether 30 exists.
- Whether 100 exists.
- Whether 40 exists after removal.
Expected Output
HashSet: [10, 20, 30, 40, 50]

Add duplicate 10: false

Does 30 exist? true

Does 100 exist? false

After removing 40: [10, 20, 30, 50]

Final Size: 4

Note: HashSet does not guarantee output order.
9. Quick Revision
Concept	Meaning
HashSet	Stores unique elements
Internal Working	Uses HashMap
Hashing	Determines storage location
Duplicate Prevention	Uses hashCode() and equals()
add()	Inserts an element
contains()	Checks element existence
remove()	Removes an element
size()	Returns the number of elements