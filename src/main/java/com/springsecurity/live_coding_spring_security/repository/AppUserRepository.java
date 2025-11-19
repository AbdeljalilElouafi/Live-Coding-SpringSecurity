package com.springsecurity.live_coding_spring_security.repository;

import com.springsecurity.live_coding_spring_security.entity.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppUserRepository extends JpaRepository<AppUser, Long> {
    AppUser findByUsername(String username);
}