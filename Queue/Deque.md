####    Part 2: Deque (Double-Ended Queue)
1. What is Deque?
Definition:

Deque stands for Double-Ended Queue. It is a linear data structure that allows insertion and deletion from both ends.

Unlike a normal Queue, Deque supports operations at both the front and rear.
2. Important Deque Methods
Java provides the Deque interface.
Front Operations	Rear Operations
addFirst()	addLast()
offerFirst()	offerLast()
removeFirst()	removeLast()
pollFirst()	pollLast()
getFirst()	getLast()
peekFirst()	peekLast()
3. Practical Example — ArrayDeque
ArrayDeque is a resizable-array implementation of the Deque interface.

It can be used as both a Queue and a Stack.