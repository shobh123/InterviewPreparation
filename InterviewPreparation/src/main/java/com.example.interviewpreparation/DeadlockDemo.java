package com.example.interviewpreparation;

/**
 * DeadlockDemo provides code samples for deadlock, starvation, and livelock in Java threads.
 */
public class DeadlockDemo {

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
     * Demonstrates starvation (one thread never gets CPU)
     */
    public void starvationDemo() {
        final Object lock = new Object();
        Thread greedy = new Thread(() -> {
            while (true) {
                synchronized (lock) {
                    System.out.println("Greedy thread running");
                }
            }
        });
        Thread starved = new Thread(() -> {
            while (true) {
                synchronized (lock) {
                    System.out.println("Starved thread running");
                }
            }
        });
        greedy.setPriority(Thread.MAX_PRIORITY);
        starved.setPriority(Thread.MIN_PRIORITY);
        greedy.start(); starved.start();
        // Starved thread may never run
    }

    /**
     * Demonstrates livelock (threads keep running but never progress)
     */
    public void livelockDemo() {
        final Object lockA = new Object();
        final Object lockB = new Object();
        final boolean[] flag = {true};
        Thread t1 = new Thread(() -> {
            while (flag[0]) {
                synchronized (lockA) {
                    System.out.println("Thread 1 trying");
                    flag[0] = false;
                }
            }
        });
        Thread t2 = new Thread(() -> {
            while (!flag[0]) {
                synchronized (lockB) {
                    System.out.println("Thread 2 trying");
                    flag[0] = true;
                }
            }
        });
        t1.start(); t2.start();
        // Threads keep running but never progress
    }

    /**
     * Entry point to run all demos
     */
    public static void main(String[] args) {
        DeadlockDemo demo = new DeadlockDemo();
        System.out.println("--- Deadlock Demo ---");
        demo.deadlockDemo();
        System.out.println("--- Starvation Demo ---");
        demo.starvationDemo();
        System.out.println("--- Livelock Demo ---");
        demo.livelockDemo();
    }
}

