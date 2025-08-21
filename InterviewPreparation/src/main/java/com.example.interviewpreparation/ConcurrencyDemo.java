package com.example.interviewpreparation;

import java.util.concurrent.*;
import java.util.*;
import java.util.concurrent.locks.ReentrantLock;

/**
 * ConcurrencyDemo provides code samples for concurrency topics in Java Collections.
 * Includes deadlock, ReentrantLock, CopyOnWriteArrayList, ConcurrentHashMap, synchronized block,
 * ConcurrentModificationException, BlockingQueue, and concurrent collections.
 */
public class ConcurrencyDemo {

    /**
     * Demonstrates deadlock scenario
     */
    public void deadlockDemo() {
        final Object lockA = new Object();
        final Object lockB = new Object();
        Thread t1 = new Thread(() -> {
            synchronized (lockA) {
                try { Thread.sleep(100); } catch (InterruptedException ignored) {}
                synchronized (lockB) {
                    System.out.println("Thread 1 acquired both locks");
                }
            }
        });
        Thread t2 = new Thread(() -> {
            synchronized (lockB) {
                try { Thread.sleep(100); } catch (InterruptedException ignored) {}
                synchronized (lockA) {
                    System.out.println("Thread 2 acquired both locks");
                }
            }
        });
        t1.start(); t2.start();
        // This will likely deadlock
    }

    /**
     * Demonstrates ReentrantLock usage
     */
    public void reentrantLockDemo() {
        ReentrantLock lock = new ReentrantLock();
        lock.lock();
        try {
            System.out.println("Inside critical section");
        } finally {
            lock.unlock();
        }
    }

    /**
     * Demonstrates CopyOnWriteArrayList (thread-safe list)
     */
    public void copyOnWriteArrayListDemo() {
        CopyOnWriteArrayList<String> cowList = new CopyOnWriteArrayList<>();
        cowList.add("A"); cowList.add("B");
        for (String s : cowList) {
            cowList.add("C"); // Safe, no ConcurrentModificationException
        }
        System.out.println("CopyOnWriteArrayList: " + cowList);
    }

    /**
     * Demonstrates ConcurrentHashMap (thread-safe map)
     */
    public void concurrentHashMapDemo() {
        ConcurrentHashMap<String, Integer> map = new ConcurrentHashMap<>();
        map.put("A", 1); map.put("B", 2);
        System.out.println("ConcurrentHashMap: " + map);
    }

    /**
     * Demonstrates synchronized block
     */
    public void synchronizedBlockDemo() {
        List<String> list = new ArrayList<>();
        synchronized (list) {
            list.add("A");
            System.out.println("Synchronized block: " + list);
        }
    }

    /**
     * Demonstrates ConcurrentModificationException
     */
    public void concurrentModificationExceptionDemo() {
        List<String> list = new ArrayList<>();
        list.add("A"); list.add("B");
        try {
            for (String s : list) {
                list.remove(s); // Throws ConcurrentModificationException
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("Caught ConcurrentModificationException");
        }
    }

    /**
     * Demonstrates BlockingQueue
     */
    public void blockingQueueDemo() throws InterruptedException {
        BlockingQueue<String> queue = new ArrayBlockingQueue<>(2);
        queue.put("A");
        queue.put("B");
        // queue.put("C"); // Would block until space is available
        System.out.println("BlockingQueue take: " + queue.take()); // "A"
        System.out.println("BlockingQueue: " + queue);
    }

    /**
     * Entry point to run all demos
     */
    public static void main(String[] args) throws InterruptedException {
        ConcurrencyDemo demo = new ConcurrencyDemo();
        System.out.println("--- Deadlock Demo ---");
        demo.deadlockDemo();
        System.out.println("--- ReentrantLock Demo ---");
        demo.reentrantLockDemo();
        System.out.println("--- CopyOnWriteArrayList Demo ---");
        demo.copyOnWriteArrayListDemo();
        System.out.println("--- ConcurrentHashMap Demo ---");
        demo.concurrentHashMapDemo();
        System.out.println("--- Synchronized Block Demo ---");
        demo.synchronizedBlockDemo();
        System.out.println("--- ConcurrentModificationException Demo ---");
        demo.concurrentModificationExceptionDemo();
        System.out.println("--- BlockingQueue Demo ---");
        demo.blockingQueueDemo();
    }
}

