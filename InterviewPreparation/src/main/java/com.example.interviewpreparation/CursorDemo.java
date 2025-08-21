package com.example.interviewpreparation;

import java.util.*;

/**
 * CursorDemo provides code samples for Iterator, ListIterator, and Enumeration.
 */
public class CursorDemo {

    /**
     * Demonstrates Iterator (forward traversal, remove)
     */
    public void iteratorDemo() {
        List<String> list = new ArrayList<>(Arrays.asList("A", "B", "C"));
        Iterator<String> iterator = list.iterator();
        System.out.print("Iterator: ");
        while (iterator.hasNext()) {
            String item = iterator.next();
            System.out.print(item + " ");
            if ("B".equals(item)) iterator.remove(); // Remove "B"
        }
        System.out.println("\nList after remove: " + list);
    }

    /**
     * Demonstrates ListIterator (forward/backward traversal)
     */
    public void listIteratorDemo() {
        List<String> list = new ArrayList<>(Arrays.asList("A", "B", "C"));
        ListIterator<String> listIterator = list.listIterator();
        System.out.print("ListIterator forward: ");
        while (listIterator.hasNext()) {
            System.out.print(listIterator.next() + " ");
        }
        System.out.print("\nListIterator backward: ");
        while (listIterator.hasPrevious()) {
            System.out.print(listIterator.previous() + " ");
        }
        System.out.println();
    }

    /**
     * Demonstrates Enumeration (legacy, for Vector)
     */
    public void enumerationDemo() {
        Vector<String> vector = new Vector<>(Arrays.asList("A", "B", "C"));
        Enumeration<String> enumeration = vector.elements();
        System.out.print("Enumeration: ");
        while (enumeration.hasMoreElements()) {
            System.out.print(enumeration.nextElement() + " ");
        }
        System.out.println();
    }

    /**
     * Entry point to run all demos
     */
    public static void main(String[] args) {
        CursorDemo demo = new CursorDemo();
        System.out.println("--- Iterator Demo ---");
        demo.iteratorDemo();
        System.out.println("--- ListIterator Demo ---");
        demo.listIteratorDemo();
        System.out.println("--- Enumeration Demo ---");
        demo.enumerationDemo();
    }
}

