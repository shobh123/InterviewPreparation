package com.example.interviewpreparation;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    /**
     * GET /api/oops/method-inner-class-sample
     * Code sample for local inner class (inner class inside a method).
     */
    @GetMapping("/method-inner-class-sample")
    public String methodInnerClassSample() {
        return "public void demo() {\n" +
               "    class LocalInner { void show() { System.out.println(\"Local Inner\"); } }\n" +
               "    LocalInner li = new LocalInner(); li.show();\n" +
               "}";
    }

    /**
     * GET /api/oops/anonymous-class-sample
     * Code sample for anonymous class.
     */
    @GetMapping("/anonymous-class-sample")
    public String anonymousClassSample() {
        return "Runnable r = new Runnable() {\n" +
               "    public void run() { System.out.println(\"Anonymous Runnable\"); }\n" +
               "}; r.run();";
    }

    /**
     * GET /api/oops/autoboxing-npe-sample
     * Code sample for autoboxing/unboxing NullPointerException.
     */
    @GetMapping("/autoboxing-npe-sample")
    public String autoboxingNpeSample() {
        return "Integer a = null;\nint b = a; // Throws NullPointerException";
    }

    /**
     * GET /api/oops/object-state-behavior-sample
     * Code sample for object state and behavior.
     */
    @GetMapping("/object-state-behavior-sample")
    public String objectStateBehaviorSample() {
        return "class Car {\n    String color; // state\n    void drive() { System.out.println(\"Driving\"); } // behavior\n}\nCar myCar = new Car(); myCar.color = \"red\"; myCar.drive();";
    }

    /**
     * GET /api/oops/java-keywords-explained
     * Explains public, class, static, void, annotations, and main method in Spring Boot.
     */
    @GetMapping("/java-keywords-explained")
    public String javaKeywordsExplained() {
        return "public: accessible from anywhere.\n" +
               "class: defines a blueprint for objects.\n" +
               "static: belongs to the class, not an instance.\n" +
               "void: method does not return a value.\n" +
               "@SpringBootApplication: marks main class for Spring Boot.\n" +
               "@RestController: marks class as REST API controller.\n" +
               "main method: entry point for Java apps. In Spring Boot, it starts the app context and embedded server.";
    }

    /**
     * GET /api/oops/springboot-oops-integration
     * Shows how OOPs concepts fit together in a Spring Boot class.
     */
    @GetMapping("/springboot-oops-integration")
    public String springbootOopsIntegration() {
        return "@SpringBootApplication\npublic class App {\n    public static void main(String[] args) {\n        SpringApplication.run(App.class, args);\n    }\n}\n\n@RestController\nclass CarController {\n    private final CarService carService; // Encapsulation, Dependency Injection\n    public CarController(CarService carService) { this.carService = carService; }\n    @GetMapping(\"/car\")\n    public Car getCar() { return carService.getCar(); }\n}\n\nclass Car {\n    private String color; // State\n    public void drive() { } // Behavior\n}\n";
    }
}
