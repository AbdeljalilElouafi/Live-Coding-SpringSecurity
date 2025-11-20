package com.springsecurity.live_coding_spring_security.controller;


import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.security.core.context.SecurityContextHolder.getContext;

@RestController
public class TestController {

    @GetMapping("/public/hello")
    public String publicHello() {
        return "Hello, this is PUBLIC content!";
    }

    @GetMapping("/private/hello")
    @PreAuthorize("hasRole('ADMIN')")
    public String privateHello() {
        return "Hello, this is PRIVATE (Secured) content!";
    }

    @GetMapping("/test")
    public String test() {
        return  getContext().getAuthentication().toString();
    }
}
