package com.example.interviewpreparation;

import java.util.concurrent.*;
import java.util.*;

/**
 * ThreadPoolDemo provides code samples for Java thread pool, ExecutorService, Callable, Future, and multitasking.
 */
public class ThreadPoolDemo {

    /**
     * Demonstrates creating a thread pool using ExecutorService
     */
    public void executorServiceDemo() throws InterruptedException, ExecutionException {
        ExecutorService executor = Executors.newFixedThreadPool(2); // 2 threads
        Runnable task = () -> System.out.println("Task executed by " + Thread.currentThread().getName());
        executor.submit(task);
        executor.submit(task);
        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.SECONDS);
    }

    /**
     * Demonstrates submitting Callable tasks and checking execution
     */
    public void callableDemo() throws InterruptedException, ExecutionException {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        Callable<String> callable = () -> {
            Thread.sleep(100);
            return "Callable result";
        };
        Future<String> future = executor.submit(callable);
        System.out.println("Task done? " + future.isDone());
        String result = future.get(); // Waits for completion
        System.out.println("Callable result: " + result);
        executor.shutdown();
    }

    /**
     * Demonstrates single task by multiple threads
     */
    public void singleTaskMultipleThreadsDemo() {
        Runnable task = () -> System.out.println("Single task by " + Thread.currentThread().getName());
        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);
        t1.start(); t2.start();
    }

    /**
     * Demonstrates multiple tasks by multiple threads
     */
    public void multipleTasksMultipleThreadsDemo() {
        Runnable task1 = () -> System.out.println("Task1 by " + Thread.currentThread().getName());
        Runnable task2 = () -> System.out.println("Task2 by " + Thread.currentThread().getName());
        Thread t1 = new Thread(task1);
        Thread t2 = new Thread(task2);
        t1.start(); t2.start();
    }

    /**
     * Demonstrates different ways of creating ExecutorService
     */
    public void executorServiceTypesDemo() {
        ExecutorService fixed = Executors.newFixedThreadPool(2);
        ExecutorService cached = Executors.newCachedThreadPool();
        ExecutorService single = Executors.newSingleThreadExecutor();
        ScheduledExecutorService scheduled = Executors.newScheduledThreadPool(1);
        fixed.shutdown(); cached.shutdown(); single.shutdown(); scheduled.shutdown();
    }

    /**
     * Entry point to run all demos
     */
    public static void main(String[] args) throws InterruptedException, ExecutionException {
        ThreadPoolDemo demo = new ThreadPoolDemo();
        System.out.println("--- ExecutorService Demo ---");
        demo.executorServiceDemo();
        System.out.println("--- Callable Demo ---");
        demo.callableDemo();
        System.out.println("--- Single Task Multiple Threads Demo ---");
        demo.singleTaskMultipleThreadsDemo();
        System.out.println("--- Multiple Tasks Multiple Threads Demo ---");
        demo.multipleTasksMultipleThreadsDemo();
        System.out.println("--- ExecutorService Types Demo ---");
        demo.executorServiceTypesDemo();
    }
}

