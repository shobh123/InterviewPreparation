package com.example.interviewpreparation;

import java.util.*;

/**
 * HashingDemo provides code samples for hashCode, equals, HashSet, HashMap, and hashing concepts.
 */
public class HashingDemo {

    /**
     * Simple User class with custom hashCode and equals
     */
    static class User {
        String name;
        int age;
        public User(String name, int age) { this.name = name; this.age = age; }
        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            User user = (User) o;
            return age == user.age && Objects.equals(name, user.name);
        }
        @Override
        public int hashCode() {
            return Objects.hash(name, age);
        }
        public String toString() { return name + "(" + age + ")"; }
    }

    /**
     * Demonstrates how HashSet ensures no duplicates using hashCode and equals
     */
    public void hashSetNoDuplicatesDemo() {
        Set<User> set = new HashSet<>();
        set.add(new User("Alice", 30));
        set.add(new User("Bob", 25));
        set.add(new User("Alice", 30)); // Duplicate, not added
        System.out.println("HashSet (no duplicates): " + set);
    }

    /**
     * Demonstrates internal working of HashMap
     */
    public void hashMapInternalDemo() {
        Map<User, String> map = new HashMap<>();
        User u1 = new User("Alice", 30);
        User u2 = new User("Bob", 25);
        User u3 = new User("Alice", 30); // Same as u1
        map.put(u1, "Engineer");
        map.put(u2, "Manager");
        map.put(u3, "Architect"); // Overwrites u1's value
        System.out.println("HashMap: " + map);
    }

    /**
     * Demonstrates hashing concept
     */
    public void hashingConceptDemo() {
        String s1 = "hello";
        String s2 = "world";
        System.out.println("hashCode of 'hello': " + s1.hashCode());
        System.out.println("hashCode of 'world': " + s2.hashCode());
    }

    /**
     * Entry point to run all demos
     */
    public static void main(String[] args) {
        HashingDemo demo = new HashingDemo();
        System.out.println("--- HashSet No Duplicates Demo ---");
        demo.hashSetNoDuplicatesDemo();
        System.out.println("--- HashMap Internal Demo ---");
        demo.hashMapInternalDemo();
        System.out.println("--- Hashing Concept Demo ---");
        demo.hashingConceptDemo();
    }
}

