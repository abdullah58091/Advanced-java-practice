### TOPIC 8 — Queue 
1. What is Queue?
Definition:

A Queue is a linear data structure that follows the FIFO (First In, First Out) principle.

Simple meaning:

The element inserted first will be removed first.

2. How Queue Works
Queue follows FIFO:
- Insertion happens at the rear.
- Removal happens from the front.

3. Queue Interface in Java
Java provides the Queue interface in the java.util package.

Important methods:
Method	Description
add()	Inserts an element; throws exception if insertion fails
offer()	Inserts an element; returns false if insertion fails
remove()	Removes the front element; throws exception if empty
poll()	Removes and returns the front element; returns null if empty
element()	Returns the front element; throws exception if empty
peek()	Returns the front element; returns null if empty
Important difference:
- remove() vs poll()
- element() vs peek()
- add() vs offer()
For normal queue operations, offer() and poll() are generally preferred because they handle failure without throwing exceptions.