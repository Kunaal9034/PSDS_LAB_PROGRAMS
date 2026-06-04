import java.util.*;

public class DSA_Kunaal {

    static final String NAME = "Kunaal 24SCSE1180586";
    static Scanner sc = new Scanner(System.in);

    static void printHeader(String title) {
        System.out.println("\n========================================");
        System.out.println("  " + title);
        System.out.println("  " + NAME);
        System.out.println("========================================");
    }

    static void showMenu() {
        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║         DSA LAB PROGRAM MENU             ║");
        System.out.println("║         " + NAME + "  ║");
        System.out.println("╠══════════════════════════════════════════╣");
        System.out.println("║  ARRAYS                                  ║");
        System.out.println("║   1.  Traverse and Display Array         ║");
        System.out.println("║   2.  Insert Element at Position         ║");
        System.out.println("║   3.  Remove Element from Array          ║");
        System.out.println("║   4.  Multiply Two Polynomials           ║");
        System.out.println("║   5.  Transpose of a Matrix              ║");
        System.out.println("╠══════════════════════════════════════════╣");
        System.out.println("║  STACK & QUEUE                           ║");
        System.out.println("║   6.  Stack Using Array                  ║");
        System.out.println("║   7.  Stack Using Linked List            ║");
        System.out.println("║   8.  Infix to Postfix Conversion        ║");
        System.out.println("║   9.  Queue Using Array                  ║");
        System.out.println("║  10.  Circular Queue                     ║");
        System.out.println("╠══════════════════════════════════════════╣");
        System.out.println("║  LINKED LIST                             ║");
        System.out.println("║  11.  Insert Node at Beginning           ║");
        System.out.println("║  12.  Delete Node from Position          ║");
        System.out.println("║  13.  Doubly Linked List                 ║");
        System.out.println("║  14.  Merge Two Sorted Linked Lists      ║");
        System.out.println("║  15.  Add Polynomials (Linked List)      ║");
        System.out.println("╠══════════════════════════════════════════╣");
        System.out.println("║  TREES                                   ║");
        System.out.println("║  16.  Build Tree (Inorder+Postorder)     ║");
        System.out.println("║  17.  Preorder Traversal                 ║");
        System.out.println("║  18.  Insert Nodes in BST                ║");
        System.out.println("║  19.  Delete Node from BST               ║");
        System.out.println("╠══════════════════════════════════════════╣");
        System.out.println("║  GRAPHS                                  ║");
        System.out.println("║  20.  Graph (Adjacency Matrix)           ║");
        System.out.println("║  21.  BFS Traversal                      ║");
        System.out.println("║  22.  DFS Traversal                      ║");
        System.out.println("╠══════════════════════════════════════════╣");
        System.out.println("║  SEARCHING & MISC                        ║");
        System.out.println("║  23.  Linear Search                      ║");
        System.out.println("║  24.  Binary Search                      ║");
        System.out.println("║  25.  Chocolate Distribution Problem     ║");
        System.out.println("║  26.  Find Peak Element                  ║");
        System.out.println("║  27.  Find Distinct Elements             ║");
        System.out.println("║  28.  Top K Frequent Elements            ║");
        System.out.println("║  29.  Previous Smaller Element           ║");
        System.out.println("║  30.  Delete Mid of a Stack              ║");
        System.out.println("╠══════════════════════════════════════════╣");
        System.out.println("║   0.  EXIT                               ║");
        System.out.println("╚══════════════════════════════════════════╝");
        System.out.print("Enter your choice: ");
    }

    static void traverseArray() {
        printHeader("1. Traverse and Display Array");
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();
        System.out.print("Array elements: ");
        for (int i = 0; i < n; i++) System.out.print(arr[i] + " ");
        System.out.println();
    }

    static void insertElement() {
        printHeader("2. Insert Element at Given Position");
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n + 1];
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();
        System.out.print("Enter position (0-indexed) to insert: ");
        int pos = sc.nextInt();
        System.out.print("Enter element to insert: ");
        int elem = sc.nextInt();
        for (int i = n; i > pos; i--) arr[i] = arr[i - 1];
        arr[pos] = elem;
        System.out.print("Array after insertion: ");
        for (int i = 0; i <= n; i++) System.out.print(arr[i] + " ");
        System.out.println();
    }

    static void removeElement() {
        printHeader("3. Remove Element from Array");
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();
        System.out.print("Enter position (0-indexed) to remove: ");
        int pos = sc.nextInt();
        System.out.println("Removed element: " + arr[pos]);
        for (int i = pos; i < n - 1; i++) arr[i] = arr[i + 1];
        System.out.print("Array after removal: ");
        for (int i = 0; i < n - 1; i++) System.out.print(arr[i] + " ");
        System.out.println();
    }

    static void multiplyPolynomials() {
        printHeader("4. Multiply Two Polynomials");
        System.out.print("Enter degree of first polynomial: ");
        int d1 = sc.nextInt();
        int[] p1 = new int[d1 + 1];
        System.out.println("Enter coefficients (highest to lowest degree):");
        for (int i = 0; i <= d1; i++) p1[i] = sc.nextInt();
        System.out.print("Enter degree of second polynomial: ");
        int d2 = sc.nextInt();
        int[] p2 = new int[d2 + 1];
        System.out.println("Enter coefficients (highest to lowest degree):");
        for (int i = 0; i <= d2; i++) p2[i] = sc.nextInt();
        int[] result = new int[d1 + d2 + 1];
        for (int i = 0; i <= d1; i++)
            for (int j = 0; j <= d2; j++)
                result[i + j] += p1[i] * p2[j];
        System.out.print("Result polynomial coefficients: ");
        for (int c : result) System.out.print(c + " ");
        System.out.println();
    }

    static void transposeMatrix() {
        printHeader("5. Transpose of a Matrix");
        System.out.print("Enter rows: ");
        int r = sc.nextInt();
        System.out.print("Enter columns: ");
        int c = sc.nextInt();
        int[][] mat = new int[r][c];
        System.out.println("Enter matrix elements:");
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                mat[i][j] = sc.nextInt();
        System.out.println("Original Matrix:");
        for (int[] row : mat) {
            for (int v : row) System.out.print(v + "\t");
            System.out.println();
        }
        System.out.println("Transposed Matrix:");
        for (int j = 0; j < c; j++) {
            for (int i = 0; i < r; i++) System.out.print(mat[i][j] + "\t");
            System.out.println();
        }
    }

    static int[] stackArr = new int[100];
    static int stackTop = -1;

    static void stackPush(int val) {
        if (stackTop == 99) { System.out.println("Stack Overflow"); return; }
        stackArr[++stackTop] = val;
        System.out.println("Pushed: " + val);
    }

    static void stackPop() {
        if (stackTop == -1) { System.out.println("Stack Underflow"); return; }
        System.out.println("Popped: " + stackArr[stackTop--]);
    }

    static void stackUsingArray() {
        printHeader("6. Stack Using Array (Push & Pop)");
        System.out.print("Enter number of push operations: ");
        int pushCount = sc.nextInt();
        for (int i = 0; i < pushCount; i++) {
            System.out.print("Enter value to push: ");
            stackPush(sc.nextInt());
        }
        System.out.print("Enter number of pop operations: ");
        int popCount = sc.nextInt();
        for (int i = 0; i < popCount; i++) stackPop();
    }

    static class SNode {
        int data;
        SNode next;
        SNode(int d) { data = d; }
    }

    static SNode stackHead = null;

    static void llPush(int val) {
        SNode node = new SNode(val);
        node.next = stackHead;
        stackHead = node;
        System.out.println("Pushed: " + val);
    }

    static void llPop() {
        if (stackHead == null) { System.out.println("Stack Underflow"); return; }
        System.out.println("Popped: " + stackHead.data);
        stackHead = stackHead.next;
    }

    static void stackUsingLinkedList() {
        printHeader("7. Stack Using Linked List");
        System.out.print("Enter number of push operations: ");
        int pushCount = sc.nextInt();
        for (int i = 0; i < pushCount; i++) {
            System.out.print("Enter value to push: ");
            llPush(sc.nextInt());
        }
        System.out.print("Enter number of pop operations: ");
        int popCount = sc.nextInt();
        for (int i = 0; i < popCount; i++) llPop();
    }

    static int precedence(char op) {
        if (op == '+' || op == '-') return 1;
        if (op == '*' || op == '/') return 2;
        if (op == '^') return 3;
        return 0;
    }

    static void infixToPostfix() {
        printHeader("8. Infix to Postfix Conversion");
        System.out.print("Enter infix expression (no spaces): ");
        String expr = sc.next();
        Stack<Character> stk = new Stack<>();
        StringBuilder postfix = new StringBuilder();
        for (char ch : expr.toCharArray()) {
            if (Character.isLetterOrDigit(ch)) {
                postfix.append(ch);
            } else if (ch == '(') {
                stk.push(ch);
            } else if (ch == ')') {
                while (!stk.isEmpty() && stk.peek() != '(') postfix.append(stk.pop());
                if (!stk.isEmpty()) stk.pop();
            } else {
                while (!stk.isEmpty() && precedence(stk.peek()) >= precedence(ch)) postfix.append(stk.pop());
                stk.push(ch);
            }
        }
        while (!stk.isEmpty()) postfix.append(stk.pop());
        System.out.println("Postfix: " + postfix);
    }

    static int[] queue = new int[100];
    static int front = -1, rear = -1;

    static void enqueue(int val) {
        if (rear == 99) { System.out.println("Queue Full"); return; }
        if (front == -1) front = 0;
        queue[++rear] = val;
        System.out.println("Enqueued: " + val);
    }

    static void dequeue() {
        if (front == -1 || front > rear) { System.out.println("Queue Empty"); return; }
        System.out.println("Dequeued: " + queue[front++]);
    }

    static void queueUsingArray() {
        printHeader("9. Queue Using Array");
        System.out.print("Enter number of enqueue operations: ");
        int en = sc.nextInt();
        for (int i = 0; i < en; i++) {
            System.out.print("Enter value to enqueue: ");
            enqueue(sc.nextInt());
        }
        System.out.print("Enter number of dequeue operations: ");
        int de = sc.nextInt();
        for (int i = 0; i < de; i++) dequeue();
    }

    static int[] cq = new int[100];
    static int cFront = -1, cRear = -1;
    static int cSize = 5;

    static void cEnqueue(int val) {
        if ((cRear + 1) % cSize == cFront) { System.out.println("Circular Queue Full"); return; }
        if (cFront == -1) { cFront = 0; cRear = 0; }
        else cRear = (cRear + 1) % cSize;
        cq[cRear] = val;
        System.out.println("Enqueued: " + val);
    }

    static void cDequeue() {
        if (cFront == -1) { System.out.println("Circular Queue Empty"); return; }
        System.out.println("Dequeued: " + cq[cFront]);
        if (cFront == cRear) { cFront = -1; cRear = -1; }
        else cFront = (cFront + 1) % cSize;
    }

    static void circularQueue() {
        printHeader("10. Circular Queue");
        System.out.print("Enter circular queue capacity: ");
        cSize = sc.nextInt();
        cq = new int[cSize];
        cFront = -1; cRear = -1;
        System.out.print("Enter number of enqueue operations: ");
        int en = sc.nextInt();
        for (int i = 0; i < en; i++) {
            System.out.print("Value to enqueue: ");
            cEnqueue(sc.nextInt());
        }
        System.out.print("Enter number of dequeue operations: ");
        int de = sc.nextInt();
        for (int i = 0; i < de; i++) cDequeue();
    }

    static class LLNode {
        int data;
        LLNode next;
        LLNode(int d) { data = d; next = null; }
    }

    static LLNode llHead = null;

    static void insertAtBeginning() {
        printHeader("11. Insert Node at Beginning of Linked List");
        System.out.print("Enter number of nodes to insert: ");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.print("Enter value: ");
            LLNode node = new LLNode(sc.nextInt());
            node.next = llHead;
            llHead = node;
        }
        System.out.print("Linked List: ");
        LLNode temp = llHead;
        while (temp != null) { System.out.print(temp.data + " -> "); temp = temp.next; }
        System.out.println("null");
    }

    static void deleteFromPosition() {
        printHeader("12. Delete Node from Given Position");
        if (llHead == null) { System.out.println("List is empty. Run option 11 first to add nodes."); return; }
        System.out.print("Current list: ");
        LLNode t = llHead;
        int count = 0;
        while (t != null) { System.out.print(t.data + " -> "); t = t.next; count++; }
        System.out.println("null");
        System.out.print("Enter position to delete (1-indexed): ");
        int pos = sc.nextInt();
        if (pos < 1 || pos > count) { System.out.println("Invalid position"); return; }
        if (pos == 1) { System.out.println("Deleted: " + llHead.data); llHead = llHead.next; return; }
        LLNode prev = llHead;
        for (int i = 1; i < pos - 1; i++) prev = prev.next;
        System.out.println("Deleted: " + prev.next.data);
        prev.next = prev.next.next;
        System.out.print("List after deletion: ");
        t = llHead;
        while (t != null) { System.out.print(t.data + " -> "); t = t.next; }
        System.out.println("null");
    }

    static class DNode {
        int data;
        DNode prev, next;
        DNode(int d) { data = d; }
    }

    static DNode dHead = null;

    static void doublyLinkedList() {
        printHeader("13. Doubly Linked List with Insertion");
        System.out.print("Enter number of nodes: ");
        int n = sc.nextInt();
        dHead = null;
        System.out.println("Enter values:");
        for (int i = 0; i < n; i++) {
            DNode node = new DNode(sc.nextInt());
            if (dHead == null) { dHead = node; }
            else {
                DNode temp = dHead;
                while (temp.next != null) temp = temp.next;
                temp.next = node;
                node.prev = temp;
            }
        }
        System.out.print("Forward traversal: ");
        DNode temp = dHead;
        DNode last = null;
        while (temp != null) { System.out.print(temp.data + " <-> "); last = temp; temp = temp.next; }
        System.out.println("null");
        System.out.print("Backward traversal: ");
        while (last != null) { System.out.print(last.data + " <-> "); last = last.prev; }
        System.out.println("null");
    }

    static class SortedNode {
        int data;
        SortedNode next;
        SortedNode(int d) { data = d; }
    }

    static SortedNode mergeSorted(SortedNode a, SortedNode b) {
        if (a == null) return b;
        if (b == null) return a;
        if (a.data <= b.data) { a.next = mergeSorted(a.next, b); return a; }
        else { b.next = mergeSorted(a, b.next); return b; }
    }

    static void mergeTwoSortedLinkedLists() {
        printHeader("14. Merge Two Sorted Linked Lists");
        System.out.print("Enter size of first sorted list: ");
        int n1 = sc.nextInt();
        SortedNode h1 = null, tail1 = null;
        System.out.println("Enter sorted values:");
        for (int i = 0; i < n1; i++) {
            SortedNode node = new SortedNode(sc.nextInt());
            if (h1 == null) { h1 = node; tail1 = node; } else { tail1.next = node; tail1 = node; }
        }
        System.out.print("Enter size of second sorted list: ");
        int n2 = sc.nextInt();
        SortedNode h2 = null, tail2 = null;
        System.out.println("Enter sorted values:");
        for (int i = 0; i < n2; i++) {
            SortedNode node = new SortedNode(sc.nextInt());
            if (h2 == null) { h2 = node; tail2 = node; } else { tail2.next = node; tail2 = node; }
        }
        SortedNode merged = mergeSorted(h1, h2);
        System.out.print("Merged list: ");
        while (merged != null) { System.out.print(merged.data + " -> "); merged = merged.next; }
        System.out.println("null");
    }

    static class PolyNode {
        int coeff, exp;
        PolyNode next;
        PolyNode(int c, int e) { coeff = c; exp = e; }
    }

    static PolyNode addPolynomials(PolyNode p1, PolyNode p2) {
        PolyNode head = null, tail = null;
        while (p1 != null && p2 != null) {
            PolyNode node;
            if (p1.exp > p2.exp) { node = new PolyNode(p1.coeff, p1.exp); p1 = p1.next; }
            else if (p1.exp < p2.exp) { node = new PolyNode(p2.coeff, p2.exp); p2 = p2.next; }
            else { node = new PolyNode(p1.coeff + p2.coeff, p1.exp); p1 = p1.next; p2 = p2.next; }
            if (head == null) { head = node; tail = node; } else { tail.next = node; tail = node; }
        }
        while (p1 != null) { PolyNode node = new PolyNode(p1.coeff, p1.exp); tail.next = node; tail = node; p1 = p1.next; }
        while (p2 != null) { PolyNode node = new PolyNode(p2.coeff, p2.exp); tail.next = node; tail = node; p2 = p2.next; }
        return head;
    }

    static void addPolynomialsLL() {
        printHeader("15. Add Two Polynomials Using Linked List");
        System.out.print("Enter number of terms in first polynomial: ");
        int n1 = sc.nextInt();
        PolyNode p1head = null, p1tail = null;
        System.out.println("Enter coeff and exponent for each term (descending exponent):");
        for (int i = 0; i < n1; i++) {
            System.out.print("Coeff: "); int c = sc.nextInt();
            System.out.print("Exp: "); int e = sc.nextInt();
            PolyNode node = new PolyNode(c, e);
            if (p1head == null) { p1head = node; p1tail = node; } else { p1tail.next = node; p1tail = node; }
        }
        System.out.print("Enter number of terms in second polynomial: ");
        int n2 = sc.nextInt();
        PolyNode p2head = null, p2tail = null;
        System.out.println("Enter coeff and exponent for each term (descending exponent):");
        for (int i = 0; i < n2; i++) {
            System.out.print("Coeff: "); int c = sc.nextInt();
            System.out.print("Exp: "); int e = sc.nextInt();
            PolyNode node = new PolyNode(c, e);
            if (p2head == null) { p2head = node; p2tail = node; } else { p2tail.next = node; p2tail = node; }
        }
        PolyNode result = addPolynomials(p1head, p2head);
        System.out.print("Result: ");
        while (result != null) {
            System.out.print(result.coeff + "x^" + result.exp);
            if (result.next != null) System.out.print(" + ");
            result = result.next;
        }
        System.out.println();
    }

    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int v) { val = v; }
    }

    static int postIndex;

    static int searchInorder(int[] inorder, int start, int end, int val) {
        for (int i = start; i <= end; i++) if (inorder[i] == val) return i;
        return -1;
    }

    static TreeNode buildTree(int[] inorder, int[] postorder, int start, int end) {
        if (start > end) return null;
        TreeNode node = new TreeNode(postorder[postIndex--]);
        int idx = searchInorder(inorder, start, end, node.val);
        node.right = buildTree(inorder, postorder, idx + 1, end);
        node.left = buildTree(inorder, postorder, start, idx - 1);
        return node;
    }

    static void preorder(TreeNode root) {
        if (root == null) return;
        System.out.print(root.val + " ");
        preorder(root.left);
        preorder(root.right);
    }

    static void inorderPrint(TreeNode root) {
        if (root == null) return;
        inorderPrint(root.left);
        System.out.print(root.val + " ");
        inorderPrint(root.right);
    }

    static void constructBinaryTree() {
        printHeader("16. Construct Binary Tree from Inorder and Postorder");
        System.out.print("Enter number of nodes: ");
        int n = sc.nextInt();
        int[] inorder = new int[n], postorder = new int[n];
        System.out.println("Enter inorder traversal:");
        for (int i = 0; i < n; i++) inorder[i] = sc.nextInt();
        System.out.println("Enter postorder traversal:");
        for (int i = 0; i < n; i++) postorder[i] = sc.nextInt();
        postIndex = n - 1;
        TreeNode root = buildTree(inorder, postorder, 0, n - 1);
        System.out.print("Preorder of constructed tree: ");
        preorder(root);
        System.out.println();
    }

    static void preorderTraversal() {
        printHeader("17. Preorder Traversal");
        System.out.print("Enter number of nodes: ");
        int n = sc.nextInt();
        int[] inorder = new int[n], postorder = new int[n];
        System.out.println("Enter inorder traversal:");
        for (int i = 0; i < n; i++) inorder[i] = sc.nextInt();
        System.out.println("Enter postorder traversal:");
        for (int i = 0; i < n; i++) postorder[i] = sc.nextInt();
        postIndex = n - 1;
        TreeNode root = buildTree(inorder, postorder, 0, n - 1);
        System.out.print("Preorder traversal: ");
        preorder(root);
        System.out.print("\nInorder traversal: ");
        inorderPrint(root);
        System.out.println();
    }

    static TreeNode insertBST(TreeNode root, int val) {
        if (root == null) return new TreeNode(val);
        if (val < root.val) root.left = insertBST(root.left, val);
        else if (val > root.val) root.right = insertBST(root.right, val);
        return root;
    }

    static void insertBSTNodes() {
        printHeader("18. Insert Nodes in Binary Search Tree");
        System.out.print("Enter number of nodes: ");
        int n = sc.nextInt();
        TreeNode bstRoot = null;
        System.out.println("Enter values:");
        for (int i = 0; i < n; i++) bstRoot = insertBST(bstRoot, sc.nextInt());
        System.out.print("Inorder (sorted): ");
        inorderPrint(bstRoot);
        System.out.println();
    }

    static TreeNode findMin(TreeNode root) {
        while (root.left != null) root = root.left;
        return root;
    }

    static TreeNode deleteBST(TreeNode root, int val) {
        if (root == null) return null;
        if (val < root.val) root.left = deleteBST(root.left, val);
        else if (val > root.val) root.right = deleteBST(root.right, val);
        else {
            if (root.left == null) return root.right;
            if (root.right == null) return root.left;
            TreeNode minNode = findMin(root.right);
            root.val = minNode.val;
            root.right = deleteBST(root.right, minNode.val);
        }
        return root;
    }

    static void deleteBSTNode() {
        printHeader("19. Delete Node from Binary Search Tree");
        System.out.print("Enter number of nodes: ");
        int n = sc.nextInt();
        TreeNode bstRoot = null;
        System.out.println("Enter values:");
        for (int i = 0; i < n; i++) bstRoot = insertBST(bstRoot, sc.nextInt());
        System.out.print("Inorder before deletion: ");
        inorderPrint(bstRoot);
        System.out.println();
        System.out.print("Enter value to delete: ");
        int delVal = sc.nextInt();
        bstRoot = deleteBST(bstRoot, delVal);
        System.out.print("Inorder after deletion: ");
        inorderPrint(bstRoot);
        System.out.println();
    }

    static void adjacencyMatrix() {
        printHeader("20. Graph Using Adjacency Matrix");
        System.out.print("Enter number of vertices: ");
        int v = sc.nextInt();
        int[][] adj = new int[v][v];
        System.out.print("Enter number of edges: ");
        int e = sc.nextInt();
        System.out.println("Enter edges (u v) 0-indexed:");
        for (int i = 0; i < e; i++) {
            int u = sc.nextInt(), w = sc.nextInt();
            adj[u][w] = 1; adj[w][u] = 1;
        }
        System.out.println("Adjacency Matrix:");
        for (int i = 0; i < v; i++) {
            for (int j = 0; j < v; j++) System.out.print(adj[i][j] + " ");
            System.out.println();
        }
    }

    static void bfs(int[][] adj, int src, int v) {
        boolean[] visited = new boolean[v];
        Queue<Integer> q = new LinkedList<>();
        visited[src] = true; q.add(src);
        System.out.print("BFS: ");
        while (!q.isEmpty()) {
            int node = q.poll();
            System.out.print(node + " ");
            for (int i = 0; i < v; i++) if (adj[node][i] == 1 && !visited[i]) { visited[i] = true; q.add(i); }
        }
        System.out.println();
    }

    static void bfsTraversal() {
        printHeader("21. BFS Traversal of Graph");
        System.out.print("Enter number of vertices: ");
        int v = sc.nextInt();
        int[][] adj = new int[v][v];
        System.out.print("Enter number of edges: ");
        int e = sc.nextInt();
        System.out.println("Enter edges (u v) 0-indexed:");
        for (int i = 0; i < e; i++) { int u = sc.nextInt(), w = sc.nextInt(); adj[u][w] = 1; adj[w][u] = 1; }
        System.out.print("Enter source vertex: ");
        int src = sc.nextInt();
        bfs(adj, src, v);
    }

    static void dfsHelper(int[][] adj, boolean[] visited, int node, int v) {
        visited[node] = true;
        System.out.print(node + " ");
        for (int i = 0; i < v; i++) if (adj[node][i] == 1 && !visited[i]) dfsHelper(adj, visited, i, v);
    }

    static void dfsTraversal() {
        printHeader("22. DFS Traversal of Graph");
        System.out.print("Enter number of vertices: ");
        int v = sc.nextInt();
        int[][] adj = new int[v][v];
        System.out.print("Enter number of edges: ");
        int e = sc.nextInt();
        System.out.println("Enter edges (u v) 0-indexed:");
        for (int i = 0; i < e; i++) { int u = sc.nextInt(), w = sc.nextInt(); adj[u][w] = 1; adj[w][u] = 1; }
        System.out.print("Enter source vertex: ");
        int src = sc.nextInt();
        boolean[] visited = new boolean[v];
        System.out.print("DFS: ");
        dfsHelper(adj, visited, src, v);
        System.out.println();
    }

    static void linearSearch() {
        printHeader("23. Linear Search");
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();
        System.out.print("Enter element to search: ");
        int key = sc.nextInt();
        boolean found = false;
        for (int i = 0; i < n; i++) if (arr[i] == key) { System.out.println("Element found at index " + i); found = true; break; }
        if (!found) System.out.println("Element not found");
    }

    static void binarySearch() {
        printHeader("24. Binary Search");
        System.out.print("Enter number of elements (sorted): ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter sorted elements:");
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();
        System.out.print("Enter element to search: ");
        int key = sc.nextInt();
        int lo = 0, hi = n - 1, result = -1;
        while (lo <= hi) {
            int mid = (lo + hi) / 2;
            if (arr[mid] == key) { result = mid; break; }
            else if (arr[mid] < key) lo = mid + 1;
            else hi = mid - 1;
        }
        if (result == -1) System.out.println("Element not found");
        else System.out.println("Element found at index " + result);
    }

    static void chocolateDistribution() {
        printHeader("25. Chocolate Distribution Problem");
        System.out.print("Enter number of packets: ");
        int n = sc.nextInt();
        int[] packets = new int[n];
        System.out.println("Enter chocolates in each packet:");
        for (int i = 0; i < n; i++) packets[i] = sc.nextInt();
        System.out.print("Enter number of students: ");
        int m = sc.nextInt();
        Arrays.sort(packets);
        int minDiff = Integer.MAX_VALUE;
        for (int i = 0; i + m - 1 < n; i++) minDiff = Math.min(minDiff, packets[i + m - 1] - packets[i]);
        System.out.println("Minimum difference: " + minDiff);
    }

    static void findPeakElement() {
        printHeader("26. Find Peak Element");
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();
        int lo = 0, hi = n - 1;
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            if (arr[mid] > arr[mid + 1]) hi = mid;
            else lo = mid + 1;
        }
        System.out.println("Peak element: " + arr[lo] + " at index " + lo);
    }

    static void findDistinctElements() {
        printHeader("27. Find Distinct Elements");
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();
        Set<Integer> set = new LinkedHashSet<>();
        for (int x : arr) set.add(x);
        System.out.print("Distinct elements: ");
        for (int x : set) System.out.print(x + " ");
        System.out.println();
    }

    static void topKFrequent() {
        printHeader("28. Top K Frequent Elements");
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();
        System.out.print("Enter K: ");
        int k = sc.nextInt();
        Map<Integer, Integer> freq = new HashMap<>();
        for (int x : arr) freq.put(x, freq.getOrDefault(x, 0) + 1);
        PriorityQueue<Map.Entry<Integer, Integer>> pq = new PriorityQueue<>((a, b) -> b.getValue() - a.getValue());
        pq.addAll(freq.entrySet());
        System.out.print("Top " + k + " frequent elements: ");
        for (int i = 0; i < k && !pq.isEmpty(); i++) System.out.print(pq.poll().getKey() + " ");
        System.out.println();
    }

    static void previousSmallerElement() {
        printHeader("29. Previous Smaller Element");
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();
        Stack<Integer> stk = new Stack<>();
        System.out.print("Previous smaller elements: ");
        for (int i = 0; i < n; i++) {
            while (!stk.isEmpty() && stk.peek() >= arr[i]) stk.pop();
            System.out.print((stk.isEmpty() ? -1 : stk.peek()) + " ");
            stk.push(arr[i]);
        }
        System.out.println();
    }

    static void deleteMidStack() {
        printHeader("30. Delete Mid of a Stack");
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        Stack<Integer> stk = new Stack<>();
        System.out.println("Enter elements (bottom to top):");
        for (int i = 0; i < n; i++) stk.push(sc.nextInt());
        int mid = (n / 2) + 1;
        Stack<Integer> temp = new Stack<>();
        for (int i = 0; i < n - mid; i++) temp.push(stk.pop());
        System.out.println("Deleted mid element: " + stk.pop());
        while (!temp.isEmpty()) stk.push(temp.pop());
        System.out.print("Stack after deletion (top to bottom): ");
        while (!stk.isEmpty()) System.out.print(stk.pop() + " ");
        System.out.println();
    }

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║      WELCOME TO DSA LAB PROGRAMS         ║");
        System.out.println("║      " + NAME + "  ║");
        System.out.println("╚══════════════════════════════════════════╝");

        int choice = -1;
        while (choice != 0) {
            showMenu();
            choice = sc.nextInt();
            switch (choice) {
                case 1:  traverseArray();             break;
                case 2:  insertElement();             break;
                case 3:  removeElement();             break;
                case 4:  multiplyPolynomials();       break;
                case 5:  transposeMatrix();           break;
                case 6:  stackUsingArray();           break;
                case 7:  stackUsingLinkedList();      break;
                case 8:  infixToPostfix();            break;
                case 9:  queueUsingArray();           break;
                case 10: circularQueue();             break;
                case 11: insertAtBeginning();         break;
                case 12: deleteFromPosition();        break;
                case 13: doublyLinkedList();          break;
                case 14: mergeTwoSortedLinkedLists(); break;
                case 15: addPolynomialsLL();          break;
                case 16: constructBinaryTree();       break;
                case 17: preorderTraversal();         break;
                case 18: insertBSTNodes();            break;
                case 19: deleteBSTNode();             break;
                case 20: adjacencyMatrix();           break;
                case 21: bfsTraversal();              break;
                case 22: dfsTraversal();              break;
                case 23: linearSearch();              break;
                case 24: binarySearch();              break;
                case 25: chocolateDistribution();     break;
                case 26: findPeakElement();           break;
                case 27: findDistinctElements();      break;
                case 28: topKFrequent();              break;
                case 29: previousSmallerElement();    break;
                case 30: deleteMidStack();            break;
                case 0:
                    System.out.println("\n╔══════════════════════════════════════════╗");
                    System.out.println("║   Thank you! Program exiting...          ║");
                    System.out.println("║   " + NAME + "  ║");
                    System.out.println("╚══════════════════════════════════════════╝");
                    break;
                default:
                    System.out.println("Invalid choice! Please enter a number between 0 and 30.");
            }
        }
    }
}
