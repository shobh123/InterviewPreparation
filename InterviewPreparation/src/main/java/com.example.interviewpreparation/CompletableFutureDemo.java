package com.example.interviewpreparation;

import java.util.concurrent.*;

/**
 * CompletableFutureDemo provides code samples for CompletableFuture, async tasks, and combining results.
 */
public class CompletableFutureDemo {

    /**
     * Demonstrates basic CompletableFuture async task
     */
    public void basicCompletableFutureDemo() throws ExecutionException, InterruptedException {
        CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> {
            try { Thread.sleep(100); } catch (InterruptedException ignored) {}
            return "Async result";
        });
        System.out.println("CompletableFuture result: " + future.get());
    }

    /**
     * Demonstrates combining results from multiple CompletableFutures
     */
    public void combineCompletableFuturesDemo() throws ExecutionException, InterruptedException {
        CompletableFuture<Integer> f1 = CompletableFuture.supplyAsync(() -> 10);
        CompletableFuture<Integer> f2 = CompletableFuture.supplyAsync(() -> 20);
        CompletableFuture<Integer> combined = f1.thenCombine(f2, Integer::sum);
        System.out.println("Combined result: " + combined.get());
    }

    /**
     * Demonstrates handling exceptions in CompletableFuture
     */
    public void exceptionHandlingDemo() throws ExecutionException, InterruptedException {
        CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> {
            if (true) throw new RuntimeException("Error!");
            return "Success";
        }).exceptionally(ex -> "Handled: " + ex.getMessage());
        System.out.println("Exception handled: " + future.get());
    }

    /**
     * Entry point to run all demos
     */
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        CompletableFutureDemo demo = new CompletableFutureDemo();
        System.out.println("--- Basic CompletableFuture Demo ---");
        demo.basicCompletableFutureDemo();
        System.out.println("--- Combine CompletableFutures Demo ---");
        demo.combineCompletableFuturesDemo();
        System.out.println("--- Exception Handling Demo ---");
        demo.exceptionHandlingDemo();
    }
}

