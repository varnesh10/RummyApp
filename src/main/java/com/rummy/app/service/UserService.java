package com.rummy.app.service;

import com.rummy.app.entity.Users;
import com.rummy.app.entity.UserStatus;
import com.rummy.app.entity.KycStatus;
import com.rummy.app.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // 🔹 Create / Save User
    public Users saveUser(String username, String mobile, String email) {

        Users user = new Users();
        user.setUsername(username);
        user.setMobile(mobile);
        user.setEmail(email);

        // default values
        user.setStatus(UserStatus.ACTIVE);
        user.setKycStatus(KycStatus.PENDING);

        return userRepository.save(user);
    }

    // 🔹 Find user by email
    public Optional<Users> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    // 🔹 Check email exists
    public boolean emailExists(String email) {
        return userRepository.existsByEmail(email);
    }

    // 🔹 Update last login time
    public void updateLastLogin(Long userId) {
        userRepository.findById(userId).ifPresent(user -> {
            user.setLastLogin(LocalDateTime.now());
            userRepository.save(user);
        });
    }
}
