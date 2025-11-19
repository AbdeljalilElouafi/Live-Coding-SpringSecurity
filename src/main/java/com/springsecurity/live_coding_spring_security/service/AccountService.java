package com.springsecurity.live_coding_spring_security.service;

import com.springsecurity.live_coding_spring_security.entity.AppUser;


public interface AccountService {
    AppUser addNewUser(String username, String password, String role);
    AppUser loadUserByUsername(String username);
}
