package com.example.interviewpreparation;

/**
 * Demonstrates Association, Aggregation, and Composition in Java.
 * Each concept is explained with code and comments.
 */
public class RelationshipDemo {
    // Association: Teacher and Student can exist independently
    class Teacher {
        String name;
    }
    class Student {
        String name;
    }
    // Association: Teacher has a Student
    Teacher teacher = new Teacher();
    Student student = new Student();

    // Aggregation: Department has Employees, Employees can exist independently
    class Employee {
        String name;
    }
    class Department {
        Employee[] employees;
        Department(Employee[] employees) {
            this.employees = employees;
        }
    }

    // Composition: House has Rooms, Rooms cannot exist without House
    class Room {
        String type;
        Room(String type) { this.type = type; }
    }
    class House {
        Room room;
        House(String roomType) {
            this.room = new Room(roomType); // Room created inside House
        }
    }

    // --- More OOPs Relationship Demos ---

    /**
     * Demonstrates Association with a method.
     * Association: Teacher and Student can exist independently, but can be related.
     */
    public void associationDemo() {
        Teacher teacher = new Teacher();
        Student student = new Student();
        // Association: teacher teaches student
        System.out.println(teacher + " teaches " + student);
    }

    /**
     * Demonstrates Aggregation with a method.
     * Aggregation: Department has Employees, but Employees can exist independently.
     */
    public void aggregationDemo() {
        Employee e1 = new Employee();
        Employee e2 = new Employee();
        Department dept = new Department(new Employee[]{e1, e2});
        System.out.println("Department has employees: " + dept.employees.length);
    }

    /**
     * Demonstrates Composition with a method.
     * Composition: House has Rooms, Rooms cannot exist without House.
     */
    public void compositionDemo() {
        House house = new House("Bedroom");
        System.out.println("House has room: " + house.room.type);
    }

    // --- Method Overloading Demo ---
    /**
     * Demonstrates method overloading: same method name, different parameters.
     */
    public int add(int a, int b) { return a + b; }
    public double add(double a, double b) { return a + b; }
    public int add(int a, int b, int c) { return a + b + c; }

    // --- Method Overriding Demo ---
    /**
     * Animal base class for overriding demo.
     */
    class Animal {
        public void sound() { System.out.println("Animal sound"); }
    }
    /**
     * Dog subclass overrides sound().
     */
    class Dog extends Animal {
        @Override
        public void sound() { System.out.println("Dog barks"); }
    }

    // --- Interface Implementation Demo ---
    interface Drawable {
        void draw();
    }
    class Circle implements Drawable {
        public void draw() { System.out.println("Drawing Circle"); }
    }

    // --- Abstract Class Demo ---
    abstract class Shape {
        abstract void draw();
    }
    class Square extends Shape {
        void draw() { System.out.println("Drawing Square"); }
    }

    // --- Autoboxing/Unboxing Edge Case Demo ---
    public void autoboxingDemo() {
        Integer a = null;
        try {
            int b = a; // NullPointerException
        } catch (NullPointerException e) {
            System.out.println("Autoboxing can cause NullPointerException if Integer is null");
        }
    }

    // --- Equals vs == Demo ---
    public void equalsVsDoubleEqualsDemo() {
        String s1 = new String("hello");
        String s2 = new String("hello");
        System.out.println(s1 == s2); // false (reference)
        System.out.println(s1.equals(s2)); // true (value)
    }

    // --- hashCode/equals contract Demo ---
    class Person {
        String name;
        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Person person = (Person) o;
            return name.equals(person.name);
        }
        @Override
        public int hashCode() {
            return name.hashCode();
        }
    }

    // --- Upcasting/Downcasting Demo ---
    public void upcastingDowncastingDemo() {
        Animal a = new Dog(); // Upcasting
        a.sound(); // Dog barks
        if (a instanceof Dog) {
            Dog d = (Dog) a; // Downcasting
            d.sound();
        }
    }

    // --- Anonymous Class Demo ---
    public void anonymousClassDemo() {
        Runnable r = new Runnable() {
            public void run() { System.out.println("Anonymous Runnable"); }
        };
        r.run();
    }

    // --- Static Inner Class Demo ---
    static class StaticInner {
        void show() { System.out.println("Static Inner Class"); }
    }

    // --- Inner Class Demo ---
    class Inner {
        void show() { System.out.println("Inner Class"); }
    }

    // --- this() and super() Demo ---
    class Parent {
        Parent() { System.out.println("Parent constructor"); }
    }
    class Child extends Parent {
        Child() { super(); System.out.println("Child constructor"); }
    }

    // --- Multiple Classes in File Demo ---
    class AnotherClass {
        void show() { System.out.println("Another class in file"); }
    }

    // --- Main Method Overloading Demo ---
    public static void main(String[] args) {
        System.out.println("Main method");
    }
    public static void main(int x) {
        System.out.println("Overloaded main: " + x);
    }

    // --- Interface Default/Static Method Demo (Java 8+) ---
    interface ModernInterface {
        default void defaultMethod() { System.out.println("Default method"); }
        static void staticMethod() { System.out.println("Static method"); }
    }

    // --- Abstract vs Interface Demo ---
    abstract class AbstractDemo {
        abstract void show();
        void concrete() { System.out.println("Concrete method in abstract class"); }
    }
    interface InterfaceDemo {
        void show();
    }
}
