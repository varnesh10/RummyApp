package com.rummy.app.service;

import com.rummy.app.entity.Users;
import com.rummy.app.repository.UserRepository;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    private final String JWT_SECRET = "secretKey123"; // example secret

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Registration
    public Users register(String username, String password) {
        if (userRepository.findByUsername(username).isPresent()) {
            throw new RuntimeException("User already exists");
        }
        Users user = new Users();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));
        return userRepository.save(user);
    }

    // Login
    @SuppressWarnings("deprecation")
	public String login(String username, String password) {

        // 1. Fetch user
        Users user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 2. Validate password
        boolean passwordValid = passwordEncoder.matches(password, user.getPassword());
        if (!passwordValid) {
            throw new RuntimeException("Password mismatch");
        }

        // 3. Generate JWT token
        Date issuedAt = new Date();
        Date expiryAt = new Date(issuedAt.getTime() + (60 * 60 * 1000)); // 1 hour

        return Jwts.builder()
                .setSubject(user.getUsername())
                .setIssuedAt(issuedAt)
                .setExpiration(expiryAt)
                .claim("userId", user.getId())
                .claim("email", user.getEmail())
                .signWith(SignatureAlgorithm.HS256, JWT_SECRET)
                .compact();
    }
}
