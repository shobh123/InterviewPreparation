package com.example.interviewpreparation;

import java.util.*;

/**
 * CollectionDemo provides code samples and explanations for Java Collection Framework.
 * Each method demonstrates usage and internal behavior of List, Set, Queue, Deque, and their implementations.
 */
public class CollectionDemo {

    /**
     * Demonstrates List interface and its implementations: ArrayList, LinkedList, Vector
     */
    public void listDemo() {
        // ArrayList: dynamic array, fast random access
        List<String> arrayList = new ArrayList<>();
        arrayList.add("A");
        arrayList.add("B");
        arrayList.add("A"); // Duplicates allowed
        System.out.println("ArrayList: " + arrayList);

        // LinkedList: doubly-linked list, fast insert/remove
        List<String> linkedList = new LinkedList<>();
        linkedList.add("A");
        linkedList.add("B");
        ((LinkedList<String>) linkedList).addFirst("C"); // Only in LinkedList
        System.out.println("LinkedList: " + linkedList);

        // Vector: synchronized dynamic array (legacy)
        List<String> vector = new Vector<>();
        vector.add("A");
        vector.add("B");
        System.out.println("Vector: " + vector);
    }

    /**
     * Demonstrates Set interface and its implementations: HashSet, LinkedHashSet, TreeSet
     */
    public void setDemo() {
        // HashSet: no order, fast operations
        Set<String> hashSet = new HashSet<>();
        hashSet.add("A");
        hashSet.add("B");
        hashSet.add("A"); // Duplicate ignored
        System.out.println("HashSet: " + hashSet);

        // LinkedHashSet: maintains insertion order
        Set<String> linkedHashSet = new LinkedHashSet<>();
        linkedHashSet.add("A");
        linkedHashSet.add("B");
        linkedHashSet.add("A");
        System.out.println("LinkedHashSet: " + linkedHashSet);

        // TreeSet: sorted order
        Set<String> treeSet = new TreeSet<>();
        treeSet.add("B");
        treeSet.add("A");
        treeSet.add("C");
        System.out.println("TreeSet: " + treeSet);
    }

    /**
     * Demonstrates Queue and Deque interfaces and their implementations
     */
    public void queueDequeDemo() {
        // Queue: FIFO, LinkedList implementation
        Queue<String> queue = new LinkedList<>();
        queue.add("A");
        queue.add("B");
        System.out.println("Queue poll: " + queue.poll()); // "A"
        System.out.println("Queue: " + queue);

        // PriorityQueue: elements ordered by priority
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.add(5);
        pq.add(1);
        pq.add(3);
        System.out.println("PriorityQueue poll: " + pq.poll()); // 1
        System.out.println("PriorityQueue: " + pq);

        // Deque: double-ended queue, ArrayDeque implementation
        Deque<String> deque = new ArrayDeque<>();
        deque.addFirst("A");
        deque.addLast("B");
        System.out.println("Deque removeFirst: " + deque.removeFirst()); // "A"
        System.out.println("Deque removeLast: " + deque.removeLast()); // "B"
    }

    /**
     * Demonstrates Array vs ArrayList
     */
    public void arrayVsArrayListDemo() {
        // Array: fixed size
        String[] arr = new String[2];
        arr[0] = "A";
        arr[1] = "B";
        System.out.println("Array: " + Arrays.toString(arr));

        // ArrayList: dynamic size
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add("A");
        arrayList.add("B");
        System.out.println("ArrayList: " + arrayList);
    }

    /**
     * Demonstrates ArrayList vs LinkedList vs HashSet
     */
    public void comparisonDemo() {
        ArrayList<String> arrayList = new ArrayList<>();
        LinkedList<String> linkedList = new LinkedList<>();
        HashSet<String> hashSet = new HashSet<>();
        arrayList.add("A"); arrayList.add("B"); arrayList.add("A");
        linkedList.add("A"); linkedList.add("B"); linkedList.add("A");
        hashSet.add("A"); hashSet.add("B"); hashSet.add("A");
        System.out.println("ArrayList: " + arrayList); // Duplicates, ordered
        System.out.println("LinkedList: " + linkedList); // Duplicates, ordered
        System.out.println("HashSet: " + hashSet); // Unique, unordered
    }

    /**
     * Shows how to use List vs Set in practical cases
     */
    public void listVsSetDemo() {
        List<String> list = new ArrayList<>();
        list.add("A"); list.add("B"); list.add("A"); // Duplicates allowed
        Set<String> set = new HashSet<>(list); // Removes duplicates
        System.out.println("List: " + list);
        System.out.println("Set from List: " + set);
    }

    /**
     * Shows internal working and usage for each collection
     */
    public void internalWorkingDemo() {
        // ArrayList: dynamic array
        ArrayList<Integer> arrList = new ArrayList<>();
        for (int i = 0; i < 5; i++) arrList.add(i);
        System.out.println("ArrayList internal: " + arrList);

        // LinkedList: nodes
        LinkedList<Integer> lList = new LinkedList<>();
        for (int i = 0; i < 5; i++) lList.add(i);
        lList.addFirst(-1); lList.addLast(5);
        System.out.println("LinkedList internal: " + lList);

        // HashSet: backed by HashMap
        HashSet<Integer> hSet = new HashSet<>();
        for (int i = 0; i < 5; i++) hSet.add(i);
        hSet.add(2); // Duplicate ignored
        System.out.println("HashSet internal: " + hSet);

        // TreeSet: sorted
        TreeSet<Integer> tSet = new TreeSet<>(hSet);
        System.out.println("TreeSet internal: " + tSet);
    }

    /**
     * Demonstrates HashSet vs LinkedHashSet
     */
    public void hashSetVsLinkedHashSetDemo() {
        HashSet<String> hashSet = new HashSet<>();
        hashSet.add("B"); hashSet.add("A"); hashSet.add("C");
        System.out.println("HashSet (unordered): " + hashSet);

        LinkedHashSet<String> linkedHashSet = new LinkedHashSet<>();
        linkedHashSet.add("B"); linkedHashSet.add("A"); linkedHashSet.add("C");
        System.out.println("LinkedHashSet (ordered): " + linkedHashSet);
    }

    /**
     * Demonstrates TreeMap vs TreeSet
     */
    public void treeMapVsTreeSetDemo() {
        TreeMap<String, Integer> treeMap = new TreeMap<>();
        treeMap.put("B", 2); treeMap.put("A", 1); treeMap.put("C", 3);
        System.out.println("TreeMap (sorted by key): " + treeMap);

        TreeSet<String> treeSet = new TreeSet<>();
        treeSet.add("B"); treeSet.add("A"); treeSet.add("C");
        System.out.println("TreeSet (sorted by value): " + treeSet);
    }

    /**
     * Demonstrates HashMap vs HashTable
     */
    public void hashMapVsHashTableDemo() {
        HashMap<String, Integer> hashMap = new HashMap<>();
        hashMap.put("A", 1); hashMap.put("B", 2);
        hashMap.put(null, 3); // Allowed
        System.out.println("HashMap: " + hashMap);

        Hashtable<String, Integer> hashTable = new Hashtable<>();
        hashTable.put("A", 1); hashTable.put("B", 2);
        // hashTable.put(null, 3); // Not allowed, throws NullPointerException
        System.out.println("HashTable: " + hashTable);
    }

    /**
     * Demonstrates Stack vs Queue
     */
    public void stackVsQueueDemo() {
        Stack<String> stack = new Stack<>();
        stack.push("A"); stack.push("B");
        System.out.println("Stack pop (LIFO): " + stack.pop()); // "B"

        Queue<String> queue = new LinkedList<>();
        queue.add("A"); queue.add("B");
        System.out.println("Queue poll (FIFO): " + queue.poll()); // "A"
    }

    /**
     * Demonstrates traversing TreeSet with Iterator
     */
    public void treeSetIteratorDemo() {
        TreeSet<String> treeSet = new TreeSet<>(Arrays.asList("B", "A", "C"));
        Iterator<String> iterator = treeSet.iterator();
        System.out.print("TreeSet Iterator: ");
        while (iterator.hasNext()) {
            System.out.print(iterator.next() + " ");
        }
        System.out.println();
    }

    /**
     * Demonstrates Collection vs Collections
     */
    public void collectionVsCollectionsDemo() {
        Collection<String> collection = new ArrayList<>();
        collection.add("A"); collection.add("B");
        System.out.println("Collection: " + collection);

        List<String> list = new ArrayList<>(collection);
        Collections.reverse(list);
        System.out.println("Collections.reverse: " + list);
    }

    /**
     * Demonstrates Arrays.sort vs Collections.sort
     */
    public void arraysVsCollectionsSortDemo() {
        String[] arr = {"B", "A", "C"};
        Arrays.sort(arr);
        System.out.println("Arrays.sort: " + Arrays.toString(arr));

        List<String> list = Arrays.asList("B", "A", "C");
        Collections.sort(list);
        System.out.println("Collections.sort: " + list);
    }

    /**
     * Entry point to run all demos (extended)
     */
    public static void main(String[] args) {
        CollectionDemo demo = new CollectionDemo();
        System.out.println("--- List Demo ---");
        demo.listDemo();
        System.out.println("--- Set Demo ---");
        demo.setDemo();
        System.out.println("--- Queue/Deque Demo ---");
        demo.queueDequeDemo();
        System.out.println("--- Array vs ArrayList Demo ---");
        demo.arrayVsArrayListDemo();
        System.out.println("--- Comparison Demo ---");
        demo.comparisonDemo();
        System.out.println("--- List vs Set Demo ---");
        demo.listVsSetDemo();
        System.out.println("--- Internal Working Demo ---");
        demo.internalWorkingDemo();
        System.out.println("--- HashSet vs LinkedHashSet Demo ---");
        demo.hashSetVsLinkedHashSetDemo();
        System.out.println("--- TreeMap vs TreeSet Demo ---");
        demo.treeMapVsTreeSetDemo();
        System.out.println("--- HashMap vs HashTable Demo ---");
        demo.hashMapVsHashTableDemo();
        System.out.println("--- Stack vs Queue Demo ---");
        demo.stackVsQueueDemo();
        System.out.println("--- TreeSet Iterator Demo ---");
        demo.treeSetIteratorDemo();
        System.out.println("--- Collection vs Collections Demo ---");
        demo.collectionVsCollectionsDemo();
        System.out.println("--- Arrays.sort vs Collections.sort Demo ---");
        demo.arraysVsCollectionsSortDemo();
    }
}
