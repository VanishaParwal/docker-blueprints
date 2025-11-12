package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping; // <-- ADD THIS
import org.springframework.web.bind.annotation.RestController; // <-- ADD THIS

@SpringBootApplication
@RestController // <-- ADD THIS
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    // --- ADD THIS ENTIRE "hello" METHOD ---
    @GetMapping("/hello")
    public String hello() {
        return "Hello from Java + Docker!";
    }
    // --- END OF NEW CODE ---
}