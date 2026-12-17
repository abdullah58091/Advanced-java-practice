### TreeSet Fundamentals
1. What is TreeSet?
Definition:

TreeSet is a Java collection that stores unique elements in sorted order.

It implements the NavigableSet interface and uses a TreeMap internally.
2. HashSet vs LinkedHashSet vs TreeSet
Feature	HashSet	LinkedHashSet	TreeSet
Duplicates	Not allowed	Not allowed	Not allowed
Ordering	No guaranteed order	Insertion order	Sorted order
Internal structure	HashMap	LinkedHashMap	TreeMap
Search	O(1) average	O(1) average	O(log n)
Null	One allowed	One allowed	Not allowed with natural ordering

    public static void main(String[] args) {

        TreeSet<Integer> numbers = new TreeSet<>();



Quick Revision — Topic 7
Concept	Remember
TreeMap	Stores sorted key-value pairs
TreeSet	Stores unique sorted elements
Natural Ordering	Default sorting
Comparator	Custom sorting
Internal TreeMap	Red-Black Tree
Internal TreeSet	Uses TreeMap
TreeMap insertion	O(log n)
TreeMap searching	O(log n)
TreeSet insertion	O(log n)
TreeSet searching	O(log n)