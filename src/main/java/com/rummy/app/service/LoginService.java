package com.rummy.app.service;

import com.rummy.app.entity.Login;
import com.rummy.app.repository.LoginRepository;
import com.rummy.app.Utility.ValidationHelper;
import com.rummy.app.exception.ValidationException;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class LoginService {

    @Autowired
    private LoginRepository loginRepository;

    private final BCryptPasswordEncoder passwordEncoder =
            new BCryptPasswordEncoder();

    // REGISTER
    public Login register(Login user) {
        // Validate username
        if (!ValidationHelper.isValidUsername(user.getUsername())) {
            throw new ValidationException("Username must be 3-15 characters, letters, numbers, or underscore only");
        }

    	
    	

        if (loginRepository.findByUsername(user.getUsername()).isPresent()) {
            throw new RuntimeException("Username already exists");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return loginRepository.save(user);
    }

    // LOGIN
    public Optional<Login> login(String username, String password) {

        Optional<Login> user =
                loginRepository.findByUsername(username);

        if (user.isPresent() &&
            passwordEncoder.matches(password, user.get().getPassword())) {
            return user;
        }

        return Optional.empty();
    }
}
