package com.spring.security.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class HelloController {

    @GetMapping("/public/hello")
    public String publicHello() {
        return "Hello from PUBLIC endpoint! Anyone can see this.";
    }

    @GetMapping("/user/hello")
    public String userHello() {
        return "Hello USER! You are authenticated with role USER.";
    }

    @GetMapping("/admin/hello")
    public String adminHello() {
        return "Hello ADMIN! You are authenticated with role ADMIN.";
    }
}
