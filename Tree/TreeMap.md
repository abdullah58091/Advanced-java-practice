###  TOPIC 7 — TreeMap / TreeSet
Part 1: TreeMap Fundamentals
1. What is TreeMap?
Definition:

TreeMap is a class in Java that stores data in key-value pairs and automatically sorts its entries according to the keys.

It implements the NavigableMap interface and uses a Red-Black Tree internally.

Simple meaning:

HashMap does not guarantee ordering, LinkedHashMap maintains insertion order, but TreeMap sorts entries by keys.
2. HashMap vs LinkedHashMap vs TreeMap
Feature	HashMap	LinkedHashMap	TreeMap
Ordering	No guaranteed order	Insertion order	Sorted order
Duplicate keys	Not allowed	Not allowed	Not allowed
Null key	One allowed	One allowed	Not allowed with natural ordering
Internal structure	Hash table	Hash table + linked list	Red-Black Tree
Search	O(1) average	O(1) average	O(log n)
Insertion	O(1) average	O(1) average	O(log n)

Important observation:

We inserted keys in this order:

104, 101, 103, 102

But TreeMap automatically sorted them:

101, 102, 103, 104

This is called Natural Ordering.
Part 2: Natural Ordering
1. What is Natural Ordering?
Natural ordering means sorting elements according to their default order.

Examples:
Data Type	Natural Ordering
Integer	Ascending numerical order
String	Alphabetical (lexicographical) order
Character	Character/Unicode value order
Date	Chronological order

By default, numbers are sorted in ascending order.
2. Descending Order
TreeMap also provides:
map.descendingMap();

Example:
System.out.println(map.descendingMap());

Output:
{30=Mango, 20=Banana, 10=Apple}

Part 3: Comparator
1. What is Comparator?
Definition:

Comparator is an interface in Java used to define custom sorting logic for objects.

Simple meaning:

Natural ordering sorts according to default rules.

Comparator allows us to decide how data should be sorted.




Here:
Comparator.reverseOrder()

changes the sorting order from ascending to descending.
3. Comparable vs Comparator
Comparable	Comparator
Defines natural ordering	Defines custom ordering
Uses compareTo()	Uses compare()
Present in java.lang	Present in java.util
Implemented by the class being sorted	Can be implemented separately
Usually one natural ordering	Multiple custom orderings possible