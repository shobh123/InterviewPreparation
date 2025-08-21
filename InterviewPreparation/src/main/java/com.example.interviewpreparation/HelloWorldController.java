package com.example.interviewpreparation;

import org.springframework.web.bind.annotation.DeleteMapping; // Annotation for HTTP DELETE endpoint
import org.springframework.web.bind.annotation.GetMapping; // Annotation for HTTP GET endpoint
import org.springframework.web.bind.annotation.PatchMapping; // Annotation for HTTP PATCH endpoint
import org.springframework.web.bind.annotation.PostMapping; // Annotation for HTTP POST endpoint
import org.springframework.web.bind.annotation.PutMapping; // Annotation for HTTP PUT endpoint
import org.springframework.web.bind.annotation.RequestMapping; // Annotation for mapping HTTP requests
import org.springframework.web.bind.annotation.RequestMethod; // Enum for HTTP request methods
import org.springframework.web.bind.annotation.RestController; // Marks class as REST controller
import org.springframework.web.bind.annotation.PathVariable; // Extracts value from URL path
import org.springframework.web.bind.annotation.RequestParam; // Extracts query parameter from URL
import org.springframework.web.bind.annotation.RequestBody; // Accepts JSON data in POST request
import org.springframework.web.bind.annotation.RequestHeader; // Reads value from HTTP header
import org.springframework.validation.annotation.Validated; // Enables validation
import org.springframework.web.bind.annotation.ResponseStatus;

import java.util.Collections;
import java.util.Map;

/**
 * '@RestController' tells Spring Boot this class will handle REST API requests and responses.
 * Each method in this class is mapped to a specific HTTP endpoint.
 */
@RestController
public class HelloWorldController {
    /**
     * GET /hello
     * Returns a success response with "Hello World".
     */
    @GetMapping("/hello")
    public ApiResponse<String> helloWorld() {
        return ApiResponse.ok("Hello World");
    }

    /**
     * POST /hello
     * Returns a string for POST requests.
     */
    @PostMapping("/hello")
    public String helloWorldPost() {
        return "Hello World from POST";
    }

    /**
     * PUT /hello
     * Returns a string for PUT requests.
     */
    @PutMapping("/hello")
    public String helloWorldPut() {
        return "Hello World from PUT";
    }

    /**
     * DELETE /hello
     * Returns a string for DELETE requests.
     */
    @DeleteMapping("/hello")
    public String helloWorldDelete() {
        return "Hello World from DELETE";
    }

    /**
     * PATCH /hello
     * Returns a string for PATCH requests.
     */
    @PatchMapping("/hello")
    public String helloWorldPatch() {
        return "Hello World from PATCH";
    }

    /**
     * GET /hello-request
     * Example of using RequestMapping for GET method.
     */
    @RequestMapping(value = "/hello-request", method = RequestMethod.GET)
    public String helloWorldRequestMappingGet() {
        return "Hello World from RequestMapping GET";
    }

    /**
     * POST /hello-request
     * Example of using RequestMapping for POST method.
     */
    @RequestMapping(value = "/hello-request", method = RequestMethod.POST)
    public String helloWorldRequestMappingPost() {
        return "Hello World from RequestMapping POST";
    }

    /**
     * PUT /hello-request
     * Example of using RequestMapping for PUT method.
     */
    @RequestMapping(value = "/hello-request", method = RequestMethod.PUT)
    public String helloWorldRequestMappingPut() {
        return "Hello World from RequestMapping PUT";
    }

    /**
     * DELETE /hello-request
     * Example of using RequestMapping for DELETE method.
     */
    @RequestMapping(value = "/hello-request", method = RequestMethod.DELETE)
    public String helloWorldRequestMappingDelete() {
        return "Hello World from RequestMapping DELETE";
    }

    /**
     * PATCH /hello-request
     * Example of using RequestMapping for PATCH method.
     */
    @RequestMapping(value = "/hello-request", method = RequestMethod.PATCH)
    public String helloWorldRequestMappingPatch() {
        return "Hello World from RequestMapping PATCH";
    }

    /**
     * GET /hello/path/{name}
     * Extracts value from URL path using PathVariable.
     * Example: GET /hello/path/John returns "Hello, John!"
     */
    @GetMapping("/hello/path/{name}")
    public String helloPathVariable(@PathVariable String name) {
        return "Hello, " + name + "!";
    }

    /**
     * GET /hello/param
     * Extracts query parameter from URL using RequestParam.
     * Example: GET /hello/param?name=Jane returns "Hello, Jane!"
     */
    @GetMapping("/hello/param")
    public String helloRequestParam(@RequestParam String name) {
        return "Hello, " + name + "!";
    }

    /**
     * GET /hello/default
     * Extracts query parameter with default value.
     * Example: GET /hello/default returns "Hello, World!"
     */
    @GetMapping("/hello/default")
    public String helloDefault(@RequestParam(defaultValue = "World") String name) {
        return "Hello, " + name + "!";
    }

    /**
     * POST /hello/body
     * Accepts JSON data in POST request using RequestBody.
     * Example: POST /hello/body with {"name": "Sam"} returns "Hello, Sam!"
     */
    @PostMapping("/hello/body")
    public String helloRequestBody(@RequestBody Map<String, String> body) {
        return "Hello, " + body.getOrDefault("name", "World") + "!";
    }

    /**
     * GET /hello/header
     * Reads value from HTTP header using RequestHeader.
     * Example: GET /hello/header with header X-Name: Alex returns "Hello, Alex!"
     */
    @GetMapping("/hello/header")
    public String helloHeader(@RequestHeader("X-Name") String name) {
        return "Hello, " + name + "!";
    }

    /**
     * GET /hello/json
     * Returns response in JSON format.
     * Example: GET /hello/json returns JSON
     */
    @GetMapping(value = "/hello/json", produces = "application/json")
    public Map<String, String> helloJson() {
        return Collections.singletonMap("message", "Hello World as JSON");
    }

    /**
     * POST /hello/consume
     * Consumes request with JSON content type.
     * Example: POST /hello/consume with JSON body
     */
    @PostMapping(value = "/hello/consume", consumes = "application/json")
    public String helloConsumes(@RequestBody Map<String, String> body) {
        return "Received: " + body.getOrDefault("data", "none");
    }

    /**
     * GET /hello/multi or /hello/alias
     * Handles multiple paths for the same endpoint.
     * Example: GET /hello/multi or /hello/alias
     */
    @GetMapping({"/hello/multi", "/hello/alias"})
    public String helloMultiPath() {
        return "Hello from multiple paths!";
    }

    /**
     * GET /hello/wildcard/*
     * Handles wildcard path matching.
     * Example: GET /hello/wildcard/anything
     */
    @GetMapping("/hello/wildcard/*")
    public String helloWildcard() {
        return "Hello from wildcard path!";
    }

    /**
     * GET /hello/conditional
     * Conditional mapping based on request header.
     * Example: GET /hello/conditional with header X-Mode: special
     */
    @GetMapping(value = "/hello/conditional", headers = "X-Mode=special")
    public String helloConditional() {
        return "Hello with special header!";
    }

    /**
     * POST /hello/validate
     * Manually validates the request body. If 'name' is blank, returns an error response.
     * Otherwise, returns a success response.
     */
    @PostMapping("/hello/validate")
    public ApiResponse<HelloResponse> helloValidate(@RequestBody HelloRequest request) {
        // Manual validation: check if name is null or blank
        if (request.getName() == null || request.getName().trim().isEmpty()) {
            // Return error response using ApiResponse and ResourceNotFoundException
            throw new ResourceNotFoundException("Name must not be blank");
        }
        return ApiResponse.ok(new HelloResponse("Hello, " + request.getName() + "!", true));
    }

    /**
     * GET /hello/notfound?name=Sam
     * Throws ResourceNotFoundException if name is not "Sam".
     */
    @GetMapping("/hello/notfound")
    public ApiResponse<String> helloNotFound(@RequestParam String name) {
        if (!"Sam".equalsIgnoreCase(name)) {
            throw new ResourceNotFoundException("User with name '" + name + "' not found.");
        }
        return ApiResponse.ok("Hello, Sam!");
    }
}
