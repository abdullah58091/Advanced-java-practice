#### PriorityQueue
1. What is PriorityQueue?
Definition:

PriorityQueue is a Java collection that processes elements according to their priority rather than their insertion order.

By default, Java PriorityQueue follows natural ordering.

For integers, the smallest element has the highest priority.

Important: PriorityQueue does not maintain a fully sorted iteration order. Only the head element is guaranteed to be the least element under natural ordering.



####   Part 4: Min Heap and Max Heap
This is one of the most important parts of this topic.
1. What is Heap?
A Heap is a complete binary tree that follows a specific ordering property.

There are two main types:
- Min Heap
- Max Heap
2. Min Heap
Definition:

In a Min Heap, the parent node is always smaller than or equal to its children.

The smallest element is always at the root.

. Max Heap
Definition:

In a Max Heap, the parent node is always greater than or equal to its children.

The largest element is always at the root.

Example:
          60
         /  \
       50    40
      / \    /
     10  20  30

Root = 60

In Java:
PriorityQueue<Integer> maxHeap =
        new PriorityQueue<>(Comparator.reverseOrder());

4. Min Heap vs Max Heap
Feature	Min Heap	Max Heap
Root element	Smallest	Largest
Parent	Smaller than children	Greater than children
Java implementation	Default PriorityQueue	Reverse Comparator
Main use	Minimum element	Maximum element
Part 5: Time Complexity
Important for DSA interviews.
Operation	Queue (LinkedList)	ArrayDeque	PriorityQueue
Insert at end	O(1)	Amortized O(1)	O(log n)
Remove front	O(1)	O(1)	O(log n)
Peek	O(1)	O(1)	O(1)
Search	O(n)	O(n)	O(n)
PriorityQueue insertion and removal require heap adjustments, which take O(log n).
Part 6: Real-World Use Cases
Data Structure	Real-World Application
Queue	Printer job scheduling
Queue	Customer service systems
Deque	Browser navigation and sliding-window algorithms
ArrayDeque	Stack and queue implementation
PriorityQueue	Hospital emergency prioritization
Min Heap	Finding the smallest element
Max Heap	Finding the largest element
PriorityQueue	Dijkstra's shortest-path algorithm
Queue	BFS graph traversal


| Concept | Remember |
|---|---|
| Queue | FIFO |
| Deque | Insertion and deletion at both ends |
| ArrayDeque | Resizable-array Deque implementation |
| PriorityQueue | Processes by priority |
| Min Heap | Smallest element at root |
| Max Heap | Largest element at root |
| Queue removal | `poll()` |
| Queue front | `peek()` |
| Min Heap Java | `new PriorityQueue<>()` |
| Max Heap Java | `Comparator.reverseOrder()` |