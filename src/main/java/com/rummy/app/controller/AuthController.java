package com.rummy.app.controller;

import com.rummy.app.Dto.Dto;
import com.rummy.app.entity.Login;
import com.rummy.app.service.LoginService;
import com.rummy.app.security.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private LoginService loginService;

    @Autowired
    private JwtUtility jwtUtility;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Dto request) {
        try {
            Login user = new Login();
            user.setUsername(request.getUsername());
            user.setPassword(request.getPassword());
            return ResponseEntity.ok(loginService.register(user));
        } catch (RuntimeException ex) {
            return ResponseEntity.status(409).body(ex.getMessage());
        }
    }

    // LOGIN API
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Dto request) {

        return loginService.login(
                request.getUsername(),
                request.getPassword()
        ).map(user ->
                ResponseEntity.ok(jwtUtility.generateToken(user.getUsername()))
        ).orElse(
                ResponseEntity.status(401).body("Invalid credentials")
        );
    }
}
