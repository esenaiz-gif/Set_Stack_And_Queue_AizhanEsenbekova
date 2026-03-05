# Java Collections Practice

This repository contains **practice tasks for Java Collections Framework**, focusing on **HashSet** and **ArrayDeque**.
The exercises demonstrate how to work with sets, queues, stacks, and deque operations in Java.

---

# Practice Tasks

## Part 1 — HashSet

### 1. Unique Integers

Read a list of integers and print only **unique values** using `HashSet`.

### 2. Check Membership

Given a `HashSet<String>` of allowed usernames, implement
`isAllowed(String name)` that returns **true** if the name exists.

### 3. Set Size & Emptiness

Create a `HashSet<Integer>`, add numbers, print `size()`.
Then clear the set and print `isEmpty()`.

### 4. Remove Elements

Create a set with 5 names, remove one name using `remove()`.
Print whether the removal succeeded and the resulting set.

### 5. Bulk Add (addAll)

Create two `HashSet<Integer>` collections and add all elements from one into the other using `addAll()`.

### 6. Bulk Remove (removeAll)

Given `setA` and `setB`, remove from **A** all elements that appear in **B**.

### 7. Retain Common (retainAll)

Keep only elements that exist in **both sets**.

### 8. Contains All

Check if `setA` contains all elements of `setB`.

### 9. Deduplicate Words

Split a sentence into words and store them in a `HashSet` to remove duplicates.

### 10. Case-Insensitive Unique Words

Store words in lowercase so words like
`Apple`, `apple`, `APPLE` count as the same.

---

# Part 2 — ArrayDeque

### 11. Basic Offer / Peek / Poll

Use `ArrayDeque<Integer>` as a queue:

* `offer()`
* `peek()`
* `poll()`

### 12. Stack Behavior

Use `push()` and `pop()` to simulate a **stack of strings**.

### 13. Add First / Last

Add numbers using:

* `addFirst()`
* `addLast()`

Then iterate and print the order.

### 14. Offer First / Last Return Value

Demonstrate `offerFirst()` and `offerLast()` and print their boolean results.

### 15. Peek Variants

Show the behavior of:

* `peek()`
* `peekFirst()`
* `peekLast()`

Also demonstrate behavior on an **empty deque**.

### 16. Poll Variants

Use:

* `poll()`
* `pollFirst()`
* `pollLast()`

Continue until the deque becomes empty.

### 17. Remove First / Last Occurrence

Use:

* `removeFirstOccurrence()`
* `removeLastOccurrence()`

Print the deque after each operation.

### 18. isEmpty & Size

After each add or remove operation, print:

* `size()`
* `isEmpty()`

### 19. Clear Deque

Fill a deque, call `clear()`, and verify that:

* `peek()` returns `null`
* `isEmpty()` returns `true`

### 20. Palindrome Check

Use a **Deque** to check if a string is a palindrome by comparing characters from the front and back.

### 21. Task Scheduler System

Simulate a task scheduler using `ArrayDeque`.

High-priority tasks are added to the **front**, while normal tasks are added to the **back**.
Tasks are processed from the **front**.

Methods implemented:

```
addTask(String task, boolean highPriority)
processTask()
```

---

# Purpose

This project contains practice exercises for understanding how **Java collection data structures** work in different scenarios such as removing duplicates, queue/stack behavior, and deque operations.
