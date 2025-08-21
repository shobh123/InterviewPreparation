package com.example.interviewpreparation;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * OopsApiController demonstrates key OOPs concepts in Java with beginner-friendly explanations.
 * Each endpoint returns a summary and code sample for a specific concept.
 */
@RestController
public class OopsApiController {

    /**
     * GET /oops/class-object
     * Explains what a class and object are in Java.
     */
    @GetMapping("/oops/class-object")
    public String getClassObjectExplanation() {
        return "A class is a blueprint for objects. An object is an instance of a class.\n" +
               "Example: class Car { String color; } Car myCar = new Car();";
    }

    /**
     * GET /oops/inheritance
     * Explains inheritance with code sample.
     */
    @GetMapping("/oops/inheritance")
    public String getInheritanceExplanation() {
        return "Inheritance allows a class to acquire properties and methods of another class.\n" +
               "Example: class Animal {} class Dog extends Animal {}";
    }

    /**
     * GET /oops/polymorphism
     * Explains polymorphism with code sample.
     */
    @GetMapping("/oops/polymorphism")
    public String getPolymorphismExplanation() {
        return "Polymorphism allows objects to be treated as instances of their parent class.\n" +
               "Example: Animal a = new Dog(); a.makeSound();";
    }

    /**
     * GET /oops/encapsulation
     * Explains encapsulation with code sample.
     */
    @GetMapping("/oops/encapsulation")
    public String getEncapsulationExplanation() {
        return "Encapsulation is wrapping data and methods into a single unit (class).\n" +
               "Example: private int age; public void setAge(int a) { age = a; }";
    }

    /**
     * GET /oops/abstraction
     * Explains abstraction with code sample.
     */
    @GetMapping("/oops/abstraction")
    public String getAbstractionExplanation() {
        return "Abstraction hides complexity and shows only essential features.\n" +
               "Example: abstract class Shape { abstract void draw(); }";
    }

    /**
     * GET /oops/constructor
     * Explains constructors and constructor overloading.
     */
    @GetMapping("/oops/constructor")
    public String getConstructorExplanation() {
        return "A constructor initializes objects. Constructor overloading means having multiple constructors with different parameters.\n" +
               "Example: class Person { Person(){} Person(String name){} }";
    }

    /**
     * GET /oops/method-overloading
     * Explains method overloading.
     */
    @GetMapping("/oops/method-overloading")
    public String getMethodOverloadingExplanation() {
        return "Method overloading: multiple methods with same name but different parameters.\n" +
               "Example: void print(int a); void print(String s);";
    }

    /**
     * GET /oops/method-overriding
     * Explains method overriding.
     */
    @GetMapping("/oops/method-overriding")
    public String getMethodOverridingExplanation() {
        return "Method overriding: subclass provides specific implementation for a method in its superclass.\n" +
               "Example: class Animal { void sound(){} } class Dog extends Animal { void sound(){} }";
    }

    /**
     * GET /oops/interface
     * Explains interfaces and their implementation.
     */
    @GetMapping("/oops/interface")
    public String getInterfaceExplanation() {
        return "An interface defines a contract. Classes implement interfaces.\n" +
               "Example: interface Drawable { void draw(); } class Circle implements Drawable { void draw(){} }";
    }

    /**
     * GET /oops/abstract-class
     * Explains abstract classes and methods.
     */
    @GetMapping("/oops/abstract-class")
    public String getAbstractClassExplanation() {
        return "Abstract class: cannot be instantiated, may have abstract methods.\n" +
               "Example: abstract class Animal { abstract void sound(); }";
    }

    /**
     * GET /oops/autoboxing-unboxing
     * Explains autoboxing and unboxing.
     */
    @GetMapping("/oops/autoboxing-unboxing")
    public String getAutoboxingUnboxingExplanation() {
        return "Autoboxing: automatic conversion of primitive to object (int to Integer).\n" +
               "Unboxing: object to primitive (Integer to int).\n" +
               "Example: Integer a = 5; int b = a;";
    }

    /**
     * GET /oops/upcasting-downcasting
     * Explains upcasting and downcasting.
     */
    @GetMapping("/oops/upcasting-downcasting")
    public String getUpcastingDowncastingExplanation() {
        return "Upcasting: superclass reference to subclass object. Downcasting: subclass reference to superclass object (requires explicit cast).\n" +
               "Example: Animal a = new Dog(); Dog d = (Dog)a;";
    }

    /**
     * GET /oops/object-class
     * Explains Object class, hashCode, equals, toString.
     */
    @GetMapping("/oops/object-class")
    public String getObjectClassExplanation() {
        return "Object is the superclass of all classes. Important methods: equals(), hashCode(), toString().\n" +
               "Example: obj.equals(other), obj.hashCode(), obj.toString()";
    }

    /**
     * GET /oops/inner-class
     * Explains inner classes, static inner classes, anonymous classes.
     */
    @GetMapping("/oops/inner-class")
    public String getInnerClassExplanation() {
        return "Inner class: class inside another class. Static inner class: declared static. Anonymous class: no name, used for one-time use.\n" +
               "Example: class Outer { class Inner {} static class StaticInner {} }";
    }

    /**
     * GET /oops/coupling-cohesion
     * Explains coupling and cohesion.
     */
    @GetMapping("/oops/coupling-cohesion")
    public String getCouplingCohesionExplanation() {
        return "Coupling: degree of interdependence between modules. Low coupling is better.\n" +
               "Cohesion: degree to which elements of a module belong together. High cohesion is better.";
    }

    /**
     * GET /oops/association-aggregation-composition
     * Explains association, aggregation, and composition.
     */
    @GetMapping("/oops/association-aggregation-composition")
    public String getAssociationAggregationCompositionExplanation() {
        return "Association: relationship between two classes.\n" +
               "Aggregation: 'Has-A' relationship, weaker form, e.g. Department has Employees.\n" +
               "Composition: Stronger 'Has-A', e.g. House has Rooms, rooms can't exist without house.";
    }

    /**
     * GET /oops/main-method-overloading
     * Explains main method overloading.
     */
    @GetMapping("/oops/main-method-overloading")
    public String getMainMethodOverloadingExplanation() {
        return "You can overload main() method, but only public static void main(String[] args) is entry point.\n" +
               "Other overloaded main methods can be called like normal methods.";
    }

    /**
     * GET /oops/multiple-classes-in-file
     * Explains multiple classes in a Java source file.
     */
    @GetMapping("/oops/multiple-classes-in-file")
    public String getMultipleClassesInFileExplanation() {
        return "You can have multiple classes in a Java file, but only one public class, and file name must match public class name.";
    }

    /**
     * GET /oops/interface-tricky
     * Explains tricky things about interfaces.
     */
    @GetMapping("/oops/interface-tricky")
    public String getInterfaceTrickyExplanation() {
        return "Interfaces can have default and static methods (Java 8+).\n" +
               "A class can implement multiple interfaces. Interfaces can extend other interfaces.";
    }

    /**
     * GET /oops/abstract-vs-interface
     * Compares abstract class vs interface.
     */
    @GetMapping("/oops/abstract-vs-interface")
    public String getAbstractVsInterfaceExplanation() {
        return "Abstract class: can have state, constructors, non-abstract methods.\n" +
               "Interface: no state, only abstract methods (until Java 8+). Use interface for contract, abstract class for base implementation.";
    }

    /**
     * GET /oops/this-super
     * Explains use of this() and super().
     */
    @GetMapping("/oops/this-super")
    public String getThisSuperExplanation() {
        return "this(): calls another constructor in same class. super(): calls superclass constructor.\n" +
               "Example: class Dog extends Animal { Dog() { super(); } }";
    }

    /**
     * GET /oops/instanceof
     * Explains use of instanceof operator.
     */
    @GetMapping("/oops/instanceof")
    public String getInstanceofExplanation() {
        return "instanceof checks if object is instance of a class/interface.\n" +
               "Example: if (obj instanceof Dog) { ... }";
    }

    /**
     * GET /oops/anonymous-class
     * Explains anonymous classes.
     */
    @GetMapping("/oops/anonymous-class")
    public String getAnonymousClassExplanation() {
        return "Anonymous class: class without a name, used for one-time use, often with interfaces.\n" +
               "Example: Runnable r = new Runnable() { public void run() { } };";
    }

    // More endpoints for advanced OOPs topics will be added step-by-step.
}
