package com.example.interviewpreparation;

/**
 * SyncDemo provides code samples for synchronization, inter-thread communication, producer-consumer, and thread methods.
 */
public class SyncDemo {

    /**
     * Demonstrates synchronized block and static synchronized method
     */
    public void synchronizedDemo() {
        Object lock = new Object();
        synchronized (lock) {
            System.out.println("Inside synchronized block");
        }
    }

    /**
     * Static synchronized method
     */
    public static synchronized void staticSyncMethod() {
        System.out.println("Inside static synchronized method");
    }

    /**
     * Demonstrates join method
     */
    public void joinDemo() throws InterruptedException {
        Thread t = new Thread(() -> {
            try { Thread.sleep(100); } catch (InterruptedException ignored) {}
            System.out.println("Thread finished");
        });
        t.start();
        t.join(); // Wait for t to finish
        System.out.println("Main thread resumes after join");
    }

    /**
     * Producer-consumer problem using wait/notify
     */
    public void producerConsumerDemo() {
        final Object lock = new Object();
        final int[] buffer = {0};
        Thread producer = new Thread(() -> {
            synchronized (lock) {
                buffer[0] = 1;
                System.out.println("Produced: " + buffer[0]);
                lock.notify();
            }
        });
        Thread consumer = new Thread(() -> {
            synchronized (lock) {
                try { lock.wait(); } catch (InterruptedException ignored) {}
                System.out.println("Consumed: " + buffer[0]);
            }
        });
        consumer.start();
        producer.start();
        try { producer.join(); consumer.join(); } catch (InterruptedException ignored) {}
    }

    /**
     * Demonstrates wait, notify, notifyAll
     */
    public void waitNotifyDemo() {
        final Object lock = new Object();
        Thread t1 = new Thread(() -> {
            synchronized (lock) {
                try { lock.wait(); } catch (InterruptedException ignored) {}
                System.out.println("Thread t1 resumed");
            }
        });
        Thread t2 = new Thread(() -> {
            synchronized (lock) {
                lock.notify();
                System.out.println("Thread t2 notified t1");
            }
        });
        t1.start();
        try { Thread.sleep(50); } catch (InterruptedException ignored) {}
        t2.start();
        try { t1.join(); t2.join(); } catch (InterruptedException ignored) {}
    }

    /**
     * Entry point to run all demos
     */
    public static void main(String[] args) throws InterruptedException {
        SyncDemo demo = new SyncDemo();
        System.out.println("--- Synchronized Block Demo ---");
        demo.synchronizedDemo();
        System.out.println("--- Static Synchronized Method Demo ---");
        staticSyncMethod();
        System.out.println("--- Join Demo ---");
        demo.joinDemo();
        System.out.println("--- Producer-Consumer Demo ---");
        demo.producerConsumerDemo();
        System.out.println("--- Wait/Notify Demo ---");
        demo.waitNotifyDemo();
    }
}

