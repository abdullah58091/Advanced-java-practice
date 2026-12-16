### Part 3 — LinkedHashSet
Now let's start the next concept.
1. What is LinkedHashSet?
Definition:

LinkedHashSet is a class in Java that stores unique elements and maintains their insertion order.

It implements the Set interface.
2. HashSet vs LinkedHashSet
Feature	HashSet	LinkedHashSet
Duplicates	Not allowed	Not allowed
Insertion order	Not guaranteed	Maintained
Null	One allowed	One allowed
Internal structure	HashMap	LinkedHashMap
Performance	Generally faster	Slightly more overhead
3. Practical Example


4. Important Points
1. LinkedHashSet does not allow duplicate elements.
2. It maintains insertion order.
3. It uses LinkedHashMap internally.
4. add() returns true when an element is added successfully.
5. add() returns false when the element already exists.


### Part 4 — Basic LRU Cache
Now comes an important interview concept.
1. What is LRU?
LRU stands for Least Recently Used.

It is a cache replacement policy.

When a cache becomes full, it removes the element that has not been used for the longest time.

Example:

Cache capacity = 3
[Apple, Banana, Mango]

Now access Apple:
[Banana, Mango, Apple]

Now insert Orange:
[Mango, Apple, Orange]

Banana is removed because it was the least recently used.
2. Why LinkedHashMap?
LinkedHashMap supports access-order mode.

We can use it to maintain recently accessed entries automatically.

Java provides a method called:
removeEldestEntry()

It allows us to remove the oldest entry when the cache exceeds its capacity.

###  Q1. What does LRU stand for?
Your answer: Least Recently Used.
✅ Correct.
Q2. Why do we use true in LinkedHashMap?
Your answer: Access Order.
✅ Correct.

It moves recently accessed entries to the end of the linked list.
Q3. What is the purpose of removeEldestEntry()?
Your answer: It removes the oldest entry when the cache exceeds its capacity.
✅ Correct.

More precisely, this method checks whether the eldest entry should be removed. Returning true removes it.

####  Important Interview Revision
1. LinkedHashMap: Maintains insertion order by default.
2. Access Order: Moves accessed entries to the end.
3. LRU Cache: Removes the least recently used entry when capacity is exceeded