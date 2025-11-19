package com.springsecurity.live_coding_spring_security;

import com.springsecurity.live_coding_spring_security.service.AccountService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class LiveCodingSpringSecurityApplication {

    public static void main(String[] args) {
        SpringApplication.run(LiveCodingSpringSecurityApplication.class, args);
    }

    @Bean
    CommandLineRunner start(AccountService accountService) {
        return args -> {
            accountService.addNewUser("user1", "1234", "USER");
            accountService.addNewUser("admin", "1234", "ADMIN");
        };
    }

}
