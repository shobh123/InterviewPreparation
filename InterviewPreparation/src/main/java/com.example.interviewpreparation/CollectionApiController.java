package com.example.interviewpreparation;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;
import java.util.concurrent.*;
import java.util.stream.Collectors;

/**
 * CollectionApiController demonstrates practical usage of Java collections in a Spring Boot REST API.
 * Each endpoint shows how to use List, Set, Queue, Deque, Streams, Concurrency, and Custom Comparators.
 */
@RestController
@RequestMapping("/api")
public class CollectionApiController {

    /**
     * GET /api/list
     * Returns a List of sample strings.
     */
    @GetMapping("/list")
    public List<String> getList() {
        List<String> list = new ArrayList<>();
        list.add("Apple");
        list.add("Banana");
        list.add("Apple"); // Duplicates allowed
        return list;
    }

    /**
     * GET /api/set
     * Returns a Set of sample strings (no duplicates).
     */
    @GetMapping("/set")
    public Set<String> getSet() {
        Set<String> set = new HashSet<>();
        set.add("Apple");
        set.add("Banana");
        set.add("Apple"); // Duplicate ignored
        return set;
    }

    /**
     * GET /api/queue
     * Returns a Queue of sample strings (FIFO order).
     */
    @GetMapping("/queue")
    public Queue<String> getQueue() {
        Queue<String> queue = new LinkedList<>();
        queue.add("First");
        queue.add("Second");
        queue.add("Third");
        return queue;
    }

    /**
     * GET /api/deque
     * Returns a Deque of sample strings (double-ended queue).
     */
    @GetMapping("/deque")
    public Deque<String> getDeque() {
        Deque<String> deque = new ArrayDeque<>();
        deque.addFirst("Front");
        deque.addLast("Back");
        return deque;
    }

    /**
     * GET /api/sort
     * Returns a sorted List using a custom comparator (sort by length).
     */
    @GetMapping("/sort")
    public List<String> getSortedList() {
        List<String> list = Arrays.asList("Banana", "Apple", "Kiwi", "Watermelon");
        list = new ArrayList<>(list); // Make mutable
        list.sort(Comparator.comparingInt(String::length)); // Sort by string length
        return list;
    }

    /**
     * GET /api/stream/filter
     * Returns a filtered List using Java Streams (only items starting with 'A').
     */
    @GetMapping("/stream/filter")
    public List<String> getFilteredList() {
        List<String> list = Arrays.asList("Apple", "Banana", "Avocado", "Berry");
        return list.stream()
                .filter(s -> s.startsWith("A"))
                .collect(Collectors.toList());
    }

    /**
     * GET /api/concurrent
     * Demonstrates thread-safe collections: ConcurrentHashMap and CopyOnWriteArrayList.
     */
    @GetMapping("/concurrent")
    public Map<String, Object> getConcurrentCollections() {
        Map<String, Object> result = new HashMap<>();

        // ConcurrentHashMap: thread-safe map
        ConcurrentHashMap<String, Integer> concurrentMap = new ConcurrentHashMap<>();
        concurrentMap.put("A", 1);
        concurrentMap.put("B", 2);
        result.put("concurrentMap", concurrentMap);

        // CopyOnWriteArrayList: thread-safe list
        CopyOnWriteArrayList<String> cowList = new CopyOnWriteArrayList<>();
        cowList.add("X");
        cowList.add("Y");
        result.put("copyOnWriteArrayList", cowList);

        return result;
    }

    /**
     * GET /api/sort/comparable
     * Returns a sorted list of users using Comparable (by age).
     */
    @GetMapping("/sort/comparable")
    public List<ComparatorDemo.User> getSortedUsersComparable() {
        List<ComparatorDemo.User> users = Arrays.asList(
            new ComparatorDemo.User("Alice", 30),
            new ComparatorDemo.User("Bob", 25),
            new ComparatorDemo.User("Charlie", 35)
        );
        List<ComparatorDemo.User> sorted = new ArrayList<>(users);
        Collections.sort(sorted); // Uses compareTo
        return sorted;
    }

    /**
     * GET /api/sort/comparator
     * Returns a sorted list of users using Comparator (by name).
     */
    @GetMapping("/sort/comparator")
    public List<ComparatorDemo.User> getSortedUsersComparator() {
        List<ComparatorDemo.User> users = Arrays.asList(
            new ComparatorDemo.User("Alice", 30),
            new ComparatorDemo.User("Bob", 25),
            new ComparatorDemo.User("Charlie", 35)
        );
        List<ComparatorDemo.User> sorted = new ArrayList<>(users);
        sorted.sort(Comparator.comparing(u -> u.name));
        return sorted;
    }

    /**
     * GET /api/iterator
     * Demonstrates fail-fast iterator on ArrayList.
     */
    @GetMapping("/iterator")
    public List<String> getIteratorDemo() {
        List<String> list = new ArrayList<>(Arrays.asList("A", "B", "C"));
        Iterator<String> it = list.iterator();
        List<String> result = new ArrayList<>();
        while (it.hasNext()) {
            String item = it.next();
            result.add(item);
            // Uncomment to see fail-fast: list.remove(item);
        }
        return result;
    }

    /**
     * GET /api/listiterator
     * Demonstrates ListIterator forward and backward traversal.
     */
    @GetMapping("/listiterator")
    public List<String> getListIteratorDemo() {
        List<String> list = new ArrayList<>(Arrays.asList("A", "B", "C"));
        ListIterator<String> it = list.listIterator();
        List<String> forward = new ArrayList<>();
        while (it.hasNext()) forward.add(it.next());
        List<String> backward = new ArrayList<>();
        while (it.hasPrevious()) backward.add(it.previous());
        forward.addAll(backward); // Combine for demo
        return forward;
    }

    /**
     * GET /api/enumeration
     * Demonstrates Enumeration on Vector.
     */
    @GetMapping("/enumeration")
    public List<String> getEnumerationDemo() {
        Vector<String> vector = new Vector<>(Arrays.asList("A", "B", "C"));
        Enumeration<String> en = vector.elements();
        List<String> result = new ArrayList<>();
        while (en.hasMoreElements()) result.add(en.nextElement());
        return result;
    }

    /**
     * GET /api/failsafe
     * Demonstrates fail-safe iterator on CopyOnWriteArrayList.
     */
    @GetMapping("/failsafe")
    public List<String> getFailSafeDemo() {
        CopyOnWriteArrayList<String> list = new CopyOnWriteArrayList<>(Arrays.asList("A", "B"));
        for (String s : list) {
            list.add("C"); // No ConcurrentModificationException
        }
        return list;
    }

    /**
     * GET /api/hashset/duplicates
     * Shows how HashSet prevents duplicates using hashCode/equals.
     */
    @GetMapping("/hashset/duplicates")
    public Set<HashingDemo.User> getHashSetNoDuplicatesDemo() {
        Set<HashingDemo.User> set = new HashSet<>();
        set.add(new HashingDemo.User("Alice", 30));
        set.add(new HashingDemo.User("Bob", 25));
        set.add(new HashingDemo.User("Alice", 30)); // Duplicate, not added
        return set;
    }

    /**
     * GET /api/hashmap/internal
     * Shows internal working of HashMap with custom keys.
     */
    @GetMapping("/hashmap/internal")
    public Map<HashingDemo.User, String> getHashMapInternalDemo() {
        Map<HashingDemo.User, String> map = new HashMap<>();
        HashingDemo.User u1 = new HashingDemo.User("Alice", 30);
        HashingDemo.User u2 = new HashingDemo.User("Bob", 25);
        HashingDemo.User u3 = new HashingDemo.User("Alice", 30); // Same as u1
        map.put(u1, "Engineer");
        map.put(u2, "Manager");
        map.put(u3, "Architect"); // Overwrites u1's value
        return map;
    }

    /**
     * GET /api/blockingqueue
     * Demonstrates BlockingQueue usage.
     */
    @GetMapping("/blockingqueue")
    public List<String> getBlockingQueueDemo() throws InterruptedException {
        BlockingQueue<String> queue = new ArrayBlockingQueue<>(2);
        queue.put("A");
        queue.put("B");
        List<String> result = new ArrayList<>();
        result.add(queue.take()); // "A"
        result.addAll(queue);
        return result;
    }

    /**
     * GET /api/unsupported
     * Demonstrates UnsupportedOperationException.
     */
    @GetMapping("/unsupported")
    public String getUnsupportedOperationDemo() {
        List<String> list = Arrays.asList("A", "B");
        try {
            list.add("C"); // Throws UnsupportedOperationException
        } catch (UnsupportedOperationException e) {
            return "Caught UnsupportedOperationException";
        }
        return "No Exception";
    }

    /**
     * GET /api/initialcapacity
     * Shows initial capacity and load factor for HashMap.
     */
    @GetMapping("/initialcapacity")
    public String getInitialCapacityDemo() {
        HashMap<String, String> map = new HashMap<>(16, 0.75f); // Default
        return "Initial capacity: 16, Load factor: 0.75";
    }
}
