###  TOPIC 9 — Collections Utilities
Part 1: What is Collections Utility Class?
1. Definition
Collections is a utility class in Java that provides static methods to perform different operations on Collection Framework objects, such as sorting, searching, reversing, shuffling, and finding minimum or maximum elements.
2. Important Points
- Collections is a utility class.
- It belongs to the java.util package.
- It contains static methods.
- It provides ready-made operations for collections.
- It mainly works with Collection Framework objects, especially Lists.
3. Collection vs Collections
Collection	Collections
It is an interface.	It is a utility class.
It is part of the Collection Framework.	It provides utility methods for the Collection Framework.
It represents a group of objects.	It performs operations on collection objects.
It is implemented by classes such as ArrayList and HashSet.	It provides methods such as sort(), reverse(), and min().
### Part 2: Collections.sort()
1. Definition
Collections.sort() is used to arrange the elements of a List in ascending or natural order.
2. Ascending Order
- Arranges elements from smallest to largest for numbers.
- Arranges strings according to their natural lexicographical order.
- Uses the natural ordering of elements by default.
3. Descending Order
Descending order means arranging elements from largest to smallest.

Collections.reverseOrder() provides a reverse-order comparator that can be used with Collections.sort().
4. Important Points
- It modifies the original List.
- Elements must be mutually comparable, or a suitable Comparator must be provided.
- It uses a stable sorting algorithm, meaning equal elements retain their relative order.
- It is commonly used with ArrayList and LinkedList.
5. Time Complexity
O(n log n)

Where n represents the number of elements in the List.
### Part 3: Collections.reverse()
1. Definition
Collections.reverse() is used to reverse the existing order of elements in a List.
2. Important Points
- It reverses the current order of elements.
- It does not sort the elements.
- It modifies the original List.
- It exchanges elements from opposite positions.
- It works with Lists.
3. Difference Between sort() and reverse()
Collections.sort()	Collections.reverse()
Arranges elements in sorted order.	Reverses the existing order.
Uses natural ordering by default.	Does not compare elements for sorting.
Can arrange elements in ascending or descending order.	Changes the current sequence to its opposite.
Time complexity is O(n log n).	Time complexity is O(n).
4. Time Complexity
O(n)
### Part 4: Collections.binarySearch()
1. Definition
Collections.binarySearch() is used to search for a particular element in a sorted List using the Binary Search algorithm.
2. How Binary Search Works
Binary Search repeatedly divides the search range into two halves.

Its working process:
1. Find the middle element.
2. Compare the middle element with the target element.
3. If both are equal, the search is successful.
4. If the target is smaller, search the left half.
5. If the target is larger, search the right half.
6. Repeat until the element is found or the search range becomes empty.
3. Important Conditions
- The List must be sorted before performing binary search.
- The searching order must match the sorting order.
- It can work with natural ordering or a suitable Comparator.
- Duplicate elements may result in any matching occurrence being returned.
- It does not guarantee the first occurrence of a duplicate element.
4. Return Value
- If the element is found, it returns the index of the element.
- If the element is not found, it returns a negative value.
- The negative result represents the insertion point using the formula:
-(insertion point) - 1

The insertion point is the position where the element should be inserted to maintain the sorted order.
5. Time Complexity
List Type	Time Complexity
ArrayList / RandomAccess List	O(log n)
LinkedList	O(n)
Reason: ArrayList supports fast index-based access, whereas LinkedList requires traversal to reach a particular position.
###  Part 5: Collections.min() and Collections.max()
1. Collections.min()
Collections.min() is used to find and return the smallest element from a Collection.
2. Collections.max()
Collections.max() is used to find and return the largest element from a Collection.
3. Important Points
- Both methods return an element from the original Collection.
- They do not modify the original Collection.
- Elements must be mutually comparable, or a suitable Comparator must be provided.
- Both methods throw NoSuchElementException if the Collection is empty.
- Both methods are useful for finding minimum and maximum values.
4. Time Complexity
Method	Time Complexity
Collections.min()	O(n)
Collections.max()	O(n)
Reason: Both methods generally examine every element to identify the minimum or maximum value.
###  Part 6: Collections.frequency()
1. Definition
Collections.frequency() is used to count how many times a particular element occurs in a Collection.
2. Important Points
- It returns the total number of occurrences of a specified element.
- It does not modify the original Collection.
- It returns 0 if the specified element is not present.
- It uses the equals() method to compare elements.
- It works with different types of Collection objects.
3. Time Complexity
O(n)

Reason: It checks each element in the Collection to count matching occurrences.
###  Part 7: Other Important Collections Methods
The Collections utility class provides several additional methods.
Method	Purpose
Collections.shuffle()	Randomly rearranges the elements of a List.
Collections.swap()	Exchanges elements at two specified indexes.
Collections.copy()	Copies elements from one List to another existing List.
Collections.fill()	Replaces all elements of a List with a specified value.
Collections.replaceAll()	Replaces all occurrences of a specified old value with a new value.
Collections.rotate()	Rotates the elements of a List by a specified distance.
Collections.unmodifiableList()	Returns an unmodifiable view of a List.
Collections.disjoint()	Checks whether two Collections have no common elements.
Important Points
- shuffle() changes the order randomly.
- swap() exchanges two elements.
- copy() requires the destination List to have sufficient size.
- fill() replaces every existing element.
- replaceAll() replaces matching occurrences.
- rotate() performs circular rotation.
- unmodifiableList() prevents modification through the returned view.
- disjoint() returns true if two Collections have no common elements.
#####  Part 8: Arrays Class vs Collections Class
1. Arrays Class
The Arrays class is a utility class in Java that provides static methods to perform operations on arrays.

Important methods:
Method	Purpose
Arrays.sort()	Sorts array elements.
Arrays.binarySearch()	Searches for an element in a sorted array.
Arrays.toString()	Converts an array into a readable String representation.
Arrays.equals()	Compares two arrays for equality.
Arrays.fill()	Fills array elements with a specified value.
Arrays.copyOf()	Creates a copy of an array with a specified length.
2. Collections Class
The Collections class is a utility class that provides static methods to perform operations on Collection Framework objects.

Important methods:
Method	Purpose
Collections.sort()	Sorts List elements.
Collections.reverse()	Reverses the existing order of a List.
Collections.binarySearch()	Searches for an element in a sorted List.
Collections.min()	Finds the smallest element.
Collections.max()	Finds the largest element.
Collections.frequency()	Counts the occurrences of an element.
3. Complete Difference
Arrays Class	Collections Class
It is a utility class for arrays.	It is a utility class for collections.
It performs operations on arrays.	It performs operations on Collection Framework objects.
Arrays can store primitive and reference types.	Collection Framework implementations generally store objects.
Arrays have a fixed length.	Most collection implementations can dynamically grow or shrink.
Provides Arrays.sort().	Provides Collections.sort().
Provides Arrays.binarySearch().	Provides Collections.binarySearch().
Provides Arrays.toString().	Does not provide an equivalent Collections.toString() method.
Belongs to java.util package.	Belongs to java.util package.
4. Primitive Types vs Wrapper Classes
- Arrays can directly store primitive data types and objects.
- Collection Framework implementations store objects rather than primitive values.
- Wrapper classes are used when storing primitive values in collections.
- Java provides autoboxing and unboxing to convert between primitive types and their corresponding wrapper classes automatically.
###  Quick Revision — Topic 9
Method	Purpose	Time Complexity
Collections.sort()	Sorts elements	O(n log n)
Collections.reverse()	Reverses List order	O(n)
Collections.binarySearch()	Searches a sorted List	O(log n) for ArrayList
Collections.min()	Finds minimum element	O(n)
Collections.max()	Finds maximum element	O(n)
Collections.frequency()	Counts occurrences	O(n)
Collections.shuffle()	Randomly rearranges elements	O(n)
Collections.swap()	Swaps two elements	O(1)
Collections.fill()	Replaces all elements	O(n)
Collections.copy()	Copies elements	O(n)
Note: These complexities assume standard implementations and, where applicable, a RandomAccess List such as ArrayList.
Important Interview Questions
1. What is the Collections utility class in Java?
2. What is the difference between Collection and Collections?
3. What is the purpose of Collections.sort()?
4. What is the difference between ascending and descending order?
5. What is the difference between sort() and reverse()?
6. What is Binary Search?
7. Why must a List be sorted before using binarySearch()?
8. What does binarySearch() return if an element is not found?
9. What is the time complexity of Collections.sort()?
10. What is the difference between Collections.min() and Collections.max()?
11. What is the purpose of Collections.frequency()?
12. What is the difference between Arrays and Collections?
13. What is the purpose of Collections.shuffle()?
14. What is the difference between Collections.copy() and Collections.fill()?
15. Why are wrapper classes required when storing primitive values in collections?
Topic 9 complete — Collections Utilities.

These notes cover the theory, important methods, conditions, differences, complexities, and interview concepts.

## Important difference:
Collection  // Interface
Collections // Utility class

