package com.example.interviewpreparation;

import java.util.*;

/**
 * ComparatorDemo provides code samples for Comparable, Comparator, compare, compareTo, and custom sorting.
 */
public class ComparatorDemo {

    /**
     * User class implements Comparable for natural ordering by age
     */
    static class User implements Comparable<User> {
        String name;
        int age;
        public User(String name, int age) { this.name = name; this.age = age; }
        public int compareTo(User other) { return this.age - other.age; }
        public String toString() { return name + "(" + age + ")"; }
    }

    /**
     * Demonstrates Comparable (natural ordering)
     */
    public void comparableDemo() {
        List<User> users = Arrays.asList(new User("Alice", 30), new User("Bob", 25));
        Collections.sort(users); // Uses compareTo
        System.out.println("Comparable (by age): " + users);
    }

    /**
     * Demonstrates Comparator (custom ordering)
     */
    public void comparatorDemo() {
        List<User> users = Arrays.asList(new User("Alice", 30), new User("Bob", 25));
        users.sort(Comparator.comparing(u -> u.name)); // Sort by name
        System.out.println("Comparator (by name): " + users);
    }

    /**
     * Demonstrates compare vs compareTo
     */
    public void compareVsCompareToDemo() {
        User u1 = new User("Alice", 30);
        User u2 = new User("Bob", 25);
        // compareTo: from Comparable
        int result1 = u1.compareTo(u2); // 5
        // compare: from Comparator
        Comparator<User> byName = (a, b) -> a.name.compareTo(b.name);
        int result2 = byName.compare(u1, u2); // Negative ("Alice" < "Bob")
        System.out.println("compareTo (age): " + result1);
        System.out.println("compare (name): " + result2);
    }

    /**
     * Entry point to run all demos
     */
    public static void main(String[] args) {
        ComparatorDemo demo = new ComparatorDemo();
        System.out.println("--- Comparable Demo ---");
        demo.comparableDemo();
        System.out.println("--- Comparator Demo ---");
        demo.comparatorDemo();
        System.out.println("--- compare vs compareTo Demo ---");
        demo.compareVsCompareToDemo();
    }
}

