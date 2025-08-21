package com.example.interviewpreparation;


// Request object for validation demo
public class HelloRequest {
    /**
     * The 'name' field stores the name sent in the request body.
     * It is a private field, so only accessible via getter/setter.
     */
    private String name;

    /**
     * Getter method for 'name'.
     * 'public' means accessible from anywhere.
     * 'String' is the return type (sequence of characters).
     * 'getName' is the method name.
     * '()' means no parameters.
     * Returns the value of the 'name' field.
     */
    public String getName() {
        return name;
    }

    /**
     * Setter method for 'name'.
     * 'public' means accessible from anywhere.
     * 'void' means no return value.
     * 'setName' is the method name.
     * '(String name)' means it takes a String parameter called 'name'.
     * Sets the value of the 'name' field.
     */
    public void setName(String name) {
        this.name = name;
    }
}
