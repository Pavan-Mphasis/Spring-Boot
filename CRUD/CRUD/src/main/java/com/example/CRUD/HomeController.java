package com.example.CRUD;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String welcomeGreeting() {
        return "Welcome to Spring Boot CRUD Application!" ;
    }
}
