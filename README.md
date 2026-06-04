# PSDS Lab Programs — Java

> 30 Problem Solving & Data Structures lab programs in a single menu-driven Java file.---

## About

A comprehensive collection of 30 PSDS lab implementations built as a single interactive Java program. Each program is accessible via a numbered console menu and covers the core data structures and algorithms topics from the lab curriculum.

## How to Run

```bash
# Compile
javac DSA_Kunaal.java

# Run
java DSA_Kunaal
```

Requires Java 8 or above.

## Programs List

### Arrays
| # | Program |
|---|---------|
| 1 | Traverse and Display Array |
| 2 | Insert Element at Position |
| 3 | Remove Element from Array |
| 4 | Multiply Two Polynomials |
| 5 | Transpose of a Matrix |

### Stack & Queue
| # | Program |
|---|---------|
| 6 | Stack Using Array |
| 7 | Stack Using Linked List |
| 8 | Infix to Postfix Conversion |
| 9 | Queue Using Array |
| 10 | Circular Queue |

### Linked List
| # | Program |
|---|---------|
| 11 | Insert Node at Beginning |
| 12 | Delete Node from Position |
| 13 | Doubly Linked List |
| 14 | Merge Two Sorted Linked Lists |
| 15 | Add Polynomials (Linked List) |

### Trees
| # | Program |
|---|---------|
| 16 | Build Tree from Inorder + Postorder |
| 17 | Preorder Traversal |
| 18 | Insert Nodes in BST |
| 19 | Delete Node from BST |

### Graphs
| # | Program |
|---|---------|
| 20 | Graph using Adjacency Matrix |
| 21 | BFS Traversal |
| 22 | DFS Traversal |

### Searching & Miscellaneous
| # | Program |
|---|---------|
| 23 | Linear Search |
| 24 | Binary Search |
| 25 | Chocolate Distribution Problem |
| 26 | Find Peak Element |
| 27 | Find Distinct Elements |
| 28 | Top K Frequent Elements |
| 29 | Previous Smaller Element |
| 30 | Delete Mid of a Stack |

---

## Structure

The entire codebase is contained in a single file `DSA_Kunaal.java` with:

- A `main()` method that drives the console menu loop
- One static method per program (e.g. `traverseArray()`, `bfsTraversal()`)
- Inner static classes for data structures (linked list nodes, tree nodes, etc.)
- Shared `Scanner` instance for all console input

---

## Topics Covered

- Array manipulation and matrix operations
- Stack and Queue (array-based and linked list-based)
- Expression conversion (Infix to Postfix)
- Singly, Doubly, and Sorted Linked Lists
- Polynomial representation using arrays and linked lists
- Binary Tree construction and traversal
- Binary Search Tree (insertion and deletion)
- Graph representation, BFS, and DFS
- Searching algorithms (Linear and Binary)
- Greedy problems (Chocolate Distribution)
- Stack-based problems (Peak Element, Previous Smaller, Delete Mid)
- Frequency-based problems using HashMap and PriorityQueue

---

## Language & Dependencies

- **Language:** Java
- **Dependencies:** None (uses Java standard library only)
- **Input:** Console (stdin)
- **Output:** Console (stdout)
