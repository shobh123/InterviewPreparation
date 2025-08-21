package com.example.interviewpreparation;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * JavaConceptsApiController
 * Exposes REST endpoints for each Java and OOPs concept, with beginner-friendly definitions and code samples.
 */
@RestController
@RequestMapping("/api/java")
public class JavaConceptsApiController {
    /**
     * GET /api/java/primitive-vs-nonprimitive
     * Primitive vs Non-Primitive Data Types
     */
    @GetMapping("/primitive-vs-nonprimitive")
    public String primitiveVsNonPrimitive() {
        return "Primitive: int, float, char, boolean, etc.\n" +
               "Non-Primitive: String, Array, Class, Interface, etc.\n" +
               "Example: int a = 5; String s = \"hello\";";
    }

    /**
     * GET /api/java/cpp-vs-java
     * C++ vs Java
     */
    @GetMapping("/cpp-vs-java")
    public String cppVsJava() {
        return "C++: supports multiple inheritance, pointers, manual memory management.\n" +
               "Java: single inheritance (classes), automatic memory management (GC), platform independent.";
    }

    /**
     * GET /api/java/what-is-java
     * What is Java? Features of Java
     */
    @GetMapping("/what-is-java")
    public String whatIsJava() {
        return "Java is a high-level, object-oriented, platform-independent programming language.\n" +
               "Features: OOP, platform independence, automatic memory management, multithreading, security.";
    }

    /**
     * GET /api/java/jvm-importance
     * JVM and its importance
     */
    @GetMapping("/jvm-importance")
    public String jvmImportance() {
        return "JVM (Java Virtual Machine) executes Java bytecode, provides platform independence, manages memory, security, and garbage collection.";
    }

    /**
     * GET /api/java/default-vs-interface-vs-abstract
     * Default class vs Interface vs Abstract class
     */
    @GetMapping("/default-vs-interface-vs-abstract")
    public String defaultVsInterfaceVsAbstract() {
        return "Class: can have state, constructors, concrete methods.\n" +
               "Interface: contract, only abstract methods (Java 8+ allows default/static).\n" +
               "Abstract class: can have abstract and concrete methods, cannot be instantiated.";
    }

    /**
     * GET /api/java/access-modifiers
     * Access Modifiers in Java
     */
    @GetMapping("/access-modifiers")
    public String accessModifiers() {
        return "public: accessible everywhere.\n" +
               "protected: accessible in same package and subclasses.\n" +
               "default: accessible in same package.\n" +
               "private: accessible only in same class.";
    }

    /**
     * GET /api/java/static-final-default-keyword
     * Static vs Final vs default keyword (class, method, variable, block)
     */
    @GetMapping("/static-final-default-keyword")
    public String staticFinalDefaultKeyword() {
        return "static: belongs to class, not instance.\n" +
               "final: cannot be changed/overridden.\n" +
               "default: access modifier (package-private) or default method in interface.";
    }

    /**
     * GET /api/java/local-instance-static-variable
     * Difference between Local, Instance and Static variable
     */
    @GetMapping("/local-instance-static-variable")
    public String localInstanceStaticVariable() {
        return "Local: declared inside method, scope is method.\n" +
               "Instance: declared in class, scope is object.\n" +
               "Static: declared with static, shared by all instances.";
    }

    /**
     * GET /api/java/can-local-be-static
     * Can a local variable be defined with static keyword?
     */
    @GetMapping("/can-local-be-static")
    public String canLocalBeStatic() {
        return "No, local variables cannot be static. Only class-level variables can be static.";
    }

    /**
     * GET /api/java/lazy-vs-eager-init
     * Lazy vs Eager Initialization
     */
    @GetMapping("/lazy-vs-eager-init")
    public String lazyVsEagerInit() {
        return "Lazy: object created when needed.\n" +
               "Eager: object created at startup.\n" +
               "Example: Singleton pattern.";
    }

    /**
     * GET /api/java/no-main-method
     * Can we execute a program without main() method?
     */
    @GetMapping("/no-main-method")
    public String noMainMethod() {
        return "No, main() is entry point for Java apps. Exception: applets, servlets, frameworks.";
    }

    /**
     * GET /api/java/this-vs-super
     * this vs super keyword in Java and its usages
     */
    @GetMapping("/this-vs-super")
    public String thisVsSuper() {
        return "this: refers to current object.\n" +
               "super: refers to parent class object.\n" +
               "Used to access fields, methods, constructors.";
    }

    /**
     * GET /api/java/covariant-return-type
     * What is covariant return type?
     */
    @GetMapping("/covariant-return-type")
    public String covariantReturnType() {
        return "Subclass method can return subtype of superclass method's return type.\n" +
               "Example: Animal get() in superclass, Dog get() in subclass.";
    }

    /**
     * GET /api/java/instance-initializer-block
     * Instance Initializer block
     */
    @GetMapping("/instance-initializer-block")
    public String instanceInitializerBlock() {
        return "Block inside class, runs when object is created.\n" +
               "Example: { /* code */ }";
    }

    /**
     * GET /api/java/is-final-method-inherited
     * Is final method inherited?
     */
    @GetMapping("/is-final-method-inherited")
    public String isFinalMethodInherited() {
        return "Yes, final methods are inherited but cannot be overridden.";
    }

    /**
     * GET /api/java/blank-final-variable
     * What is blank or uninitialized final variable?
     */
    @GetMapping("/blank-final-variable")
    public String blankFinalVariable() {
        return "Final variable not initialized at declaration. Must be initialized in constructor.";
    }

    /**
     * GET /api/java/initialize-blank-final
     * Can we initialize blank final variable?
     */
    @GetMapping("/initialize-blank-final")
    public String initializeBlankFinal() {
        return "Yes, blank final variable can be initialized in constructor.";
    }

    /**
     * GET /api/java/final-parameter
     * What is final parameter?
     */
    @GetMapping("/final-parameter")
    public String finalParameter() {
        return "Parameter declared final cannot be changed inside method.";
    }

    /**
     * GET /api/java/final-constructor
     * Can we declare a constructor final?
     */
    @GetMapping("/final-constructor")
    public String finalConstructor() {
        return "No, constructors cannot be final.";
    }

    /**
     * GET /api/java/static-vs-dynamic-binding
     * Static Binding vs Dynamic Binding
     */
    @GetMapping("/static-vs-dynamic-binding")
    public String staticVsDynamicBinding() {
        return "Static: resolved at compile time (method overloading).\n" +
               "Dynamic: resolved at runtime (method overriding).";
    }

    /**
     * GET /api/java/instanceof-operator
     * InstanceOf operator
     */
    @GetMapping("/instanceof-operator")
    public String instanceofOperator() {
        return "Checks if object is instance of class/interface.\n" +
               "Example: if (obj instanceof Dog) { }";
    }

    /**
     * GET /api/java/marker-interface
     * Marker or tagged interface
     */
    @GetMapping("/marker-interface")
    public String markerInterface() {
        return "Interface with no methods, used for tagging (e.g., Serializable, Cloneable).";
    }

    /**
     * GET /api/java/object-cloning
     * Object cloning in Java and why to use clone() method
     */
    @GetMapping("/object-cloning")
    public String objectCloning() {
        return "Creates copy of object. Use clone() for deep/shallow copy. Must implement Cloneable.";
    }

    /**
     * GET /api/java/wrapper-classes
     * Wrapper classes in Java
     */
    @GetMapping("/wrapper-classes")
    public String wrapperClasses() {
        return "Classes that wrap primitive types (Integer, Double, Boolean, etc.).";
    }

    /**
     * GET /api/java/serialization-deserialization
     * Serialization and deserialization in Java
     */
    @GetMapping("/serialization-deserialization")
    public String serializationDeserialization() {
        return "Serialization: converting object to byte stream.\n" +
               "Deserialization: converting byte stream to object.\n" +
               "Use Serializable interface.";
    }

    /**
     * GET /api/java/strictfp-keyword
     * Java Strictfp Keyword
     */
    @GetMapping("/strictfp-keyword")
    public String strictfpKeyword() {
        return "Ensures floating-point calculations are consistent across platforms.";
    }

    /**
     * GET /api/java/sync-vs-async
     * Sync vs async
     */
    @GetMapping("/sync-vs-async")
    public String syncVsAsync() {
        return "Sync: tasks run sequentially, wait for each other.\n" +
               "Async: tasks run independently, don't wait.";
    }

    /**
     * GET /api/java/final-vs-finally-vs-finalize
     * Final vs Finally vs Finalize
     */
    @GetMapping("/final-vs-finally-vs-finalize")
    public String finalVsFinallyVsFinalize() {
        return "final: keyword to restrict modification.\n" +
               "finally: block after try-catch, always executes.\n" +
               "finalize: method called by GC before object is destroyed.";
    }

    /**
     * GET /api/java/constructors
     * Constructors in Java
     */
    @GetMapping("/constructors")
    public String constructors() {
        return "Special method to initialize objects. Same name as class, no return type.";
    }

    /**
     * GET /api/java/package
     * What is a package in Java?
     */
    @GetMapping("/package")
    public String packageInJava() {
        return "Group of related classes and interfaces. Used for organization and access control.";
    }

    /**
     * GET /api/java/generics
     * What are generics in Java?
     */
    @GetMapping("/generics")
    public String generics() {
        return "Allow classes, interfaces, methods to operate on types specified as parameters.\n" +
               "Example: List<String> list = new ArrayList<>();";
    }

    /**
     * GET /api/java/enum
     * What is Enum in Java
     */
    @GetMapping("/enum")
    public String enumInJava() {
        return "Special class to define constants.\n" +
               "Example: enum Day { MON, TUE, WED }";
    }

    /**
     * GET /api/java/volatile-keyword
     * Explain volatile keyword in Java.
     */
    @GetMapping("/volatile-keyword")
    public String volatileKeyword() {
        return "Ensures variable is read from main memory, not cache. Used in multithreading.";
    }

    /**
     * GET /api/java/anonymous-class-advantages
     * Anonymous classes and their advantages
     */
    @GetMapping("/anonymous-class-advantages")
    public String anonymousClassAdvantages() {
        return "Allows quick implementation of interface/abstract class for one-time use. Reduces boilerplate.";
    }

    /**
     * GET /api/java/transient-variable
     * Transient variable
     */
    @GetMapping("/transient-variable")
    public String transientVariable() {
        return "Variable not serialized. Mark with 'transient' keyword.";
    }

    /**
     * GET /api/java/externalization
     * Externalization
     */
    @GetMapping("/externalization")
    public String externalization() {
        return "Custom serialization logic. Implement Externalizable interface, override writeExternal/readExternal.";
    }

    /**
     * GET /api/java/optimize-imports
     * Optimize imports in Java
     */
    @GetMapping("/optimize-imports")
    public String optimizeImports() {
        return "Remove unused imports, organize imports for readability. IDEs can optimize imports automatically.";
    }

    /**
     * GET /api/java/try-with-resources
     * Try-with-resources statement in Java
     */
    @GetMapping("/try-with-resources")
    public String tryWithResources() {
        return "Automatic resource management in try block. Resources are closed automatically.";
    }

    /**
     * GET /api/java/enum-vs-constant
     * Enum vs constant variables
     */
    @GetMapping("/enum-vs-constant")
    public String enumVsConstant() {
        return "Enum: special class, type-safe, can have methods/fields.\n" +
               "Constant: static final variable, primitive type or String.";
    }

    /**
     * GET /api/java/instanceof-vs-getclass
     * instanceof vs getClass()
     */
    @GetMapping("/instanceof-vs-getclass")
    public String instanceofVsGetClass() {
        return "instanceof: checks if object is instance of class/interface.\n" +
               "getClass(): returns runtime class of object.";
    }

    /**
     * GET /api/java/overriding-static-methods
     * Can we override static methods?
     */
    @GetMapping("/overriding-static-methods")
    public String overridingStaticMethods() {
        return "No, static methods are not overridden, they are hidden. Compile-time polymorphism.";
    }

    /**
     * GET /api/java/diamond-problem
     * Diamond problem in Java
     */
    @GetMapping("/diamond-problem")
    public String diamondProblem() {
        return "Ambiguity in multiple inheritance. Resolved by specifying parent class name.";
    }

    /**
     * GET /api/java/inner-class-vs-outer-class
     * Inner class vs Outer class
     */
    @GetMapping("/inner-class-vs-outer-class")
    public String innerClassVsOuterClass() {
        return "Inner class: nested within another class, can access outer class members.\n" +
               "Outer class: regular class, can contain inner classes.";
    }

    /**
     * GET /api/java/abstract-vs-interface
     * Abstract class vs Interface
     */
    @GetMapping("/abstract-vs-interface")
    public String abstractVsInterface() {
        return "Abstract class: can have state, constructors, concrete methods.\n" +
               "Interface: contract, only abstract methods (Java 8+ allows default/static).";
    }

    /**
     * GET /api/java/functional-interface
     * Functional interface in Java
     */
    @GetMapping("/functional-interface")
    public String functionalInterface() {
        return "Interface with exactly one abstract method. Used for lambda expressions.";
    }

    /**
     * GET /api/java/lambda-expressions
     * Lambda expressions in Java
     */
    @GetMapping("/lambda-expressions")
    public String lambdaExpressions() {
        return "Short block of code, takes parameters and returns a value. Used to implement functional interfaces.";
    }

    /**
     * GET /api/java/streams
     * Java Streams
     */
    @GetMapping("/streams")
    public String streams() {
        return "Sequence of data elements, supports sequential and parallel aggregate operations.";
    }

    /**
     * GET /api/java/optional-class
     * Optional class in Java
     */
    @GetMapping("/optional-class")
    public String optionalClass() {
        return "Container object which may or may not contain a value. Used to avoid null references.";
    }

    /**
     * GET /api/java/var-keyword
     * Java 10 var keyword
     */
    @GetMapping("/var-keyword")
    public String varKeyword() {
        return "Local variable type inference. Compiler infers type, reduces boilerplate.";
    }

    /**
     * GET /api/java/records
     * Java Records
     */
    @GetMapping("/records")
    public String records() {
        return "Special class in Java 14+, immutable data carrier, compact syntax.";
    }

    /**
     * GET /api/java/sealed-classes
     * Sealed classes in Java
     */
    @GetMapping("/sealed-classes")
    public String sealedClasses() {
        return "Class that restricts which classes can extend it. Enhances security and maintainability.";
    }

    /**
     * GET /api/java/text-blocks
     * Text blocks in Java
     */
    @GetMapping("/text-blocks")
    public String textBlocks() {
        return "Multi-line string literals, improve readability of string data.";
    }

    /**
     * GET /api/java/instance-method-references
     * Instance method references in Java
     */
    @GetMapping("/instance-method-references")
    public String instanceMethodReferences() {
        return "Short-hand syntax for lambda expressions that call an instance method.";
    }

    /**
     * GET /api/java/static-method-references
     * Static method references in Java
     */
    @GetMapping("/static-method-references")
    public String staticMethodReferences() {
        return "Short-hand syntax for lambda expressions that call a static method.";
    }

    /**
     * GET /api/java/constructor-references
     * Constructor references in Java
     */
    @GetMapping("/constructor-references")
    public String constructorReferences() {
        return "Short-hand syntax for lambda expressions that create an object.";
    }

    /**
     * GET /api/java/optional-operations
     * Optional class operations
     */
    @GetMapping("/optional-operations")
    public String optionalOperations() {
        return "isPresent(), ifPresent(), orElse(), orElseGet(), orElseThrow(), map(), flatMap().";
    }

    /**
     * GET /api/java/stream-operations
     * Stream operations in Java
     */
    @GetMapping("/stream-operations")
    public String streamOperations() {
        return "filter(), map(), flatMap(), distinct(), sorted(), peek(), limit(), skip(), forEach().";
    }

    /**
     * GET /api/java/collectors
     * Collectors in Java Streams
     */
    @GetMapping("/collectors")
    public String collectors() {
        return "reduce(), collect(), toList(), toSet(), toMap(), joining(), groupingBy(), partitioningBy().";
    }

    /**
     * GET /api/java/optional-vs-null
     * Optional vs null
     */
    @GetMapping("/optional-vs-null")
    public String optionalVsNull() {
        return "Optional: explicit container for optionality, provides methods to deal with absence of value.\n" +
               "null: implicit, can cause NullPointerException.";
    }

    /**
     * GET /api/java/stream-vs-collection
     * Stream vs Collection
     */
    @GetMapping("/stream-vs-collection")
    public String streamVsCollection() {
        return "Stream: sequence of elements, supports aggregate operations.\n" +
               "Collection: group of objects, represents data structure.";
    }

    /**
     * GET /api/java/parallel-streams
     * Parallel streams in Java
     */
    @GetMapping("/parallel-streams")
    public String parallelStreams() {
        return "Streams that run operations in parallel, utilize multiple cores for processing.";
    }

    /**
     * GET /api/java/optional-best-practices
     * Optional class best practices
     */
    @GetMapping("/optional-best-practices")
    public String optionalBestPractices() {
        return "Prefer Optional over null for optionality. Use isPresent(), ifPresent() for checks. Avoid get().";
    }

    /**
     * GET /api/java/stream-best-practices
     * Stream API best practices
     */
    @GetMapping("/stream-best-practices")
    public String streamBestPractices() {
        return "Use parallel streams for large data sets. Be cautious with stateful operations. Prefer method references.";
    }

    /**
     * GET /api/java/record-vs-class
     * Record vs Class in Java
     */
    @GetMapping("/record-vs-class")
    public String recordVsClass() {
        return "Record: special class for immutable data, compact syntax, auto-generated methods.\n" +
               "Class: regular class, can have mutable state, full control over methods.";
    }

    /**
     * GET /api/java/sealed-class-examples
     * Sealed class examples
     */
    @GetMapping("/sealed-class-examples")
    public String sealedClassExamples() {
        return "sealed class Shape permits Circle, Rectangle { }.\n" +
               "non-sealed class Square extends Shape { }.";
    }

    /**
     * GET /api/java/text-block-examples
     * Text block examples
     */
    @GetMapping("/text-block-examples")
    public String textBlockExamples() {
        return "String text = \"\"\"\n" +
               "Multi-line\n" +
               "string\n" +
               "\"\"\";";
    }

    /**
     * GET /api/java/instance-method-reference-examples
     * Instance method reference examples
     */
    @GetMapping("/instance-method-reference-examples")
    public String instanceMethodReferenceExamples() {
        return "List<String> names = Arrays.asList(\"John\", \"Jane\");\n" +
               "names.forEach(System.out::println);";
    }

    /**
     * GET /api/java/static-method-reference-examples
     * Static method reference examples
     */
    @GetMapping("/static-method-reference-examples")
    public String staticMethodReferenceExamples() {
        return "List<Integer> numbers = Arrays.asList(1, 2, 3);\n" +
               "int sum = numbers.stream().reduce(0, Integer::sum);";
    }

    /**
     * GET /api/java/constructor-reference-examples
     * Constructor reference examples
     */
    @GetMapping("/constructor-reference-examples")
    public String constructorReferenceExamples() {
        return "Supplier<Person> personSupplier = Person::new;\n" +
               "Person p = personSupplier.get();";
    }

    /**
     * GET /api/java/optional-methods-examples
     * Optional class methods examples
     */
    @GetMapping("/optional-methods-examples")
    public String optionalMethodsExamples() {
        return "Optional<String> optional = Optional.of(\"Hello\");\n" +
               "optional.ifPresent(System.out::println);";
    }

    /**
     * GET /api/java/stream-methods-examples
     * Stream methods examples
     */
    @GetMapping("/stream-methods-examples")
    public String streamMethodsExamples() {
        return "List<String> filtered = list.stream()\n" +
               "    .filter(s -> s.startsWith(\"A\"))\n" +
               "    .collect(Collectors.toList());";
    }

    /**
     * GET /api/java/collector-methods-examples
     * Collector methods examples
     */
    @GetMapping("/collector-methods-examples")
    public String collectorMethodsExamples() {
        return "Map<Integer, List<String>> groupedByLength = list.stream()\n" +
               "    .collect(Collectors.groupingBy(String::length));";
    }

    /**
     * GET /api/java/optional-vs-null-examples
     * Optional vs null examples
     */
    @GetMapping("/optional-vs-null-examples")
    public String optionalVsNullExamples() {
        return "Optional<String> optional = Optional.empty();\n" +
               "String value = optional.orElse(\"Default\");";
    }

    /**
     * GET /api/java/stream-vs-collection-examples
     * Stream vs Collection examples
     */
    @GetMapping("/stream-vs-collection-examples")
    public String streamVsCollectionExamples() {
        return "List<String> list = Arrays.asList(\"A\", \"B\", \"C\");\n" +
               "Stream<String> stream = list.stream();";
    }

    /**
     * GET /api/java/parallel-streams-examples
     * Parallel streams examples
     */
    @GetMapping("/parallel-streams-examples")
    public String parallelStreamsExamples() {
        return "List<String> list = Arrays.asList(\"A\", \"B\", \"C\");\n" +
               "list.parallelStream().forEach(System.out::println);";
    }

    /**
     * GET /api/java/optional-best-practices-examples
     * Optional best practices examples
     */
    @GetMapping("/optional-best-practices-examples")
    public String optionalBestPracticesExamples() {
        return "Optional<String> optional = Optional.ofNullable(value);\n" +
               "optional.ifPresent(v -> System.out.println(v));";
    }

    /**
     * GET /api/java/stream-best-practices-examples
     * Stream best practices examples
     */
    @GetMapping("/stream-best-practices-examples")
    public String streamBestPracticesExamples() {
        return "List<String> result = list.parallelStream()\n" +
               "    .filter(s -> s != null)\n" +
               "    .map(String::toUpperCase)\n" +
               "    .collect(Collectors.toList());";
    }
}
