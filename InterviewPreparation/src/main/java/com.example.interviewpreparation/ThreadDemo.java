package com.example.interviewpreparation;

/**
 * ThreadDemo provides code samples and explanations for Java thread basics, lifecycle, and methods.
 * Covers thread creation, states, methods, scheduling, daemon, ThreadGroup, and more.
 */
public class ThreadDemo {

    /**
     * Multiprocessing vs Multitasking vs Multithreading (comments only)
     * Multiprocessing: Multiple CPUs/processes, true parallelism
     * Multitasking: Multiple tasks (processes/threads) sharing CPU
     * Multithreading: Multiple threads in a single process sharing resources
     */

    /**
     * Thread states: NEW, RUNNABLE, BLOCKED, WAITING, TIMED_WAITING, TERMINATED
     */
    public void threadStatesDemo() {
        // States are managed by JVM, can be checked with Thread.getState()
        Thread t = new Thread(() -> {});
        System.out.println("State after creation: " + t.getState()); // NEW
        t.start();
        System.out.println("State after start: " + t.getState()); // RUNNABLE or TERMINATED (race)
    }

    /**
     * Creating a thread by extending Thread class
     */
    static class MyThread extends Thread {
        public void run() {
            System.out.println("Thread running (extends Thread)");
        }
    }

    /**
     * Creating a thread by implementing Runnable interface
     */
    static class MyRunnable implements Runnable {
        public void run() {
            System.out.println("Thread running (implements Runnable)");
        }
    }

    /**
     * Demonstrates thread methods: run, start, sleep, join, priority, daemon, yield, interrupt
     */
    public void threadMethodsDemo() throws InterruptedException {
        Thread t = new Thread(() -> {
            try {
                Thread.sleep(100);
                System.out.println("Thread woke up");
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted");
            }
        });
        t.setPriority(Thread.MAX_PRIORITY); // Set priority
        t.setDaemon(true); // Set as daemon
        t.start(); // Start thread
        t.join(); // Wait for thread to finish
        Thread.yield(); // Hint to scheduler
        t.interrupt(); // Interrupt thread
    }

    /**
     * ThreadGroup demo
     */
    public void threadGroupDemo() {
        ThreadGroup group = new ThreadGroup("MyGroup");
        Thread t1 = new Thread(group, () -> System.out.println("Thread in group"));
        t1.start();
        System.out.println("Active threads in group: " + group.activeCount());
    }

    /**
     * What if we call run() directly instead of start()? (runs in main thread)
     */
    public void runVsStartDemo() {
        Thread t = new Thread(() -> System.out.println("Thread running"));
        t.run(); // Runs in main thread, not a new thread
        t.start(); // Runs in new thread
    }

    /**
     * Daemon thread demo: JVM terminates daemon threads if no user thread
     */
    public void daemonThreadDemo() {
        Thread daemon = new Thread(() -> {
            while (true) {
                System.out.println("Daemon running");
                try { Thread.sleep(100); } catch (InterruptedException ignored) {}
            }
        });
        daemon.setDaemon(true);
        daemon.start();
        System.out.println("Main thread finished, JVM may terminate daemon");
    }

    /**
     * Entry point to run all demos
     */
    public static void main(String[] args) throws InterruptedException {
        ThreadDemo demo = new ThreadDemo();
        System.out.println("--- Thread States Demo ---");
        demo.threadStatesDemo();
        System.out.println("--- Thread Creation (extends Thread) ---");
        new MyThread().start();
        System.out.println("--- Thread Creation (implements Runnable) ---");
        new Thread(new MyRunnable()).start();
        System.out.println("--- Thread Methods Demo ---");
        demo.threadMethodsDemo();
        System.out.println("--- ThreadGroup Demo ---");
        demo.threadGroupDemo();
        System.out.println("--- run() vs start() Demo ---");
        demo.runVsStartDemo();
        System.out.println("--- Daemon Thread Demo ---");
        demo.daemonThreadDemo();
    }
}

