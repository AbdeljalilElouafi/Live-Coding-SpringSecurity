package com.springsecurity.live_coding_spring_security.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/public/hello")
    public String publicHello() {
        return "Hello, this is PUBLIC content!";
    }

    @GetMapping("/private/hello")
    public String privateHello() {
        return "Hello, this is PRIVATE (Secured) content!";
    }
}
