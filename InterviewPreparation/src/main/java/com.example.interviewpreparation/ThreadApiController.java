package com.example.interviewpreparation;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.ExecutionException;
import java.util.*;

/**
 * ThreadApiController exposes REST endpoints for Java threading and concurrency topics.
 */
@RestController
@RequestMapping("/thread")
public class ThreadApiController {

    /**
     * GET /thread/states
     * Returns thread states demo output.
     */
    @GetMapping("/states")
    public String getThreadStates() {
        ThreadDemo demo = new ThreadDemo();
        demo.threadStatesDemo();
        return "Check console for thread states output.";
    }

    /**
     * GET /thread/pool
     * Demonstrates thread pool usage.
     */
    @GetMapping("/pool")
    public String getThreadPoolDemo() throws InterruptedException, ExecutionException {
        ThreadPoolDemo demo = new ThreadPoolDemo();
        demo.executorServiceDemo();
        return "Check console for thread pool output.";
    }

    /**
     * GET /thread/callable
     * Demonstrates Callable and Future usage.
     */
    @GetMapping("/callable")
    public String getCallableDemo() throws InterruptedException, ExecutionException {
        ThreadPoolDemo demo = new ThreadPoolDemo();
        demo.callableDemo();
        return "Check console for callable output.";
    }

    /**
     * GET /thread/single-multi-task
     * Demonstrates single task by multiple threads.
     */
    @GetMapping("/single-multi-task")
    public String getSingleMultiTaskDemo() {
        ThreadPoolDemo demo = new ThreadPoolDemo();
        demo.singleTaskMultipleThreadsDemo();
        return "Check console for single task by multiple threads output.";
    }

    /**
     * GET /thread/multi-task
     * Demonstrates multiple tasks by multiple threads.
     */
    @GetMapping("/multi-task")
    public String getMultiTaskDemo() {
        ThreadPoolDemo demo = new ThreadPoolDemo();
        demo.multipleTasksMultipleThreadsDemo();
        return "Check console for multiple tasks by multiple threads output.";
    }

    /**
     * GET /thread/sync
     * Demonstrates synchronization and join.
     */
    @GetMapping("/sync")
    public String getSyncDemo() throws InterruptedException {
        SyncDemo demo = new SyncDemo();
        demo.synchronizedDemo();
        SyncDemo.staticSyncMethod();
        demo.joinDemo();
        return "Check console for sync output.";
    }

    /**
     * GET /thread/producer-consumer
     * Demonstrates producer-consumer problem.
     */
    @GetMapping("/producer-consumer")
    public String getProducerConsumerDemo() {
        SyncDemo demo = new SyncDemo();
        demo.producerConsumerDemo();
        return "Check console for producer-consumer output.";
    }

    /**
     * GET /thread/wait-notify
     * Demonstrates wait/notify/notifyAll.
     */
    @GetMapping("/wait-notify")
    public String getWaitNotifyDemo() {
        SyncDemo demo = new SyncDemo();
        demo.waitNotifyDemo();
        return "Check console for wait/notify output.";
    }

    /**
     * GET /thread/deadlock
     * Demonstrates deadlock, starvation, livelock.
     */
    @GetMapping("/deadlock")
    public String getDeadlockDemo() {
        DeadlockDemo demo = new DeadlockDemo();
        demo.deadlockDemo();
        demo.starvationDemo();
        demo.livelockDemo();
        return "Check console for deadlock/starvation/livelock output.";
    }

    /**
     * GET /thread/completablefuture
     * Demonstrates CompletableFuture usage.
     */
    @GetMapping("/completablefuture")
    public String getCompletableFutureDemo() throws ExecutionException, InterruptedException {
        CompletableFutureDemo demo = new CompletableFutureDemo();
        demo.basicCompletableFutureDemo();
        demo.combineCompletableFuturesDemo();
        demo.exceptionHandlingDemo();
        return "Check console for CompletableFuture output.";
    }
}

