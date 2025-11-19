package com.springsecurity.live_coding_spring_security.service;

import com.springsecurity.live_coding_spring_security.entity.AppUser;
import com.springsecurity.live_coding_spring_security.repository.AppUserRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@AllArgsConstructor
public class AccountServiceImpl implements AccountService {

    private AppUserRepository appUserRepository;
    private PasswordEncoder passwordEncoder;

    @Override
    public AppUser addNewUser(String username, String password, String role) {
        String encodedPassword = passwordEncoder.encode(password);
        return appUserRepository.save(new AppUser(null, username, encodedPassword, role));
    }

    @Override
    public AppUser loadUserByUsername(String username) {
        return appUserRepository.findByUsername(username);
    }
}