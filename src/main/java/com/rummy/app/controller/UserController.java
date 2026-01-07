package com.rummy.app.controller;

import com.rummy.app.entity.Users;
import com.rummy.app.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/save")
    public Users saveUser(@RequestBody Users user) {
        System.out.println("SAVE USER HIT: " + user.getEmail());
        return userService.saveUser(
                user.getUsername(),
                user.getMobile(),
                user.getEmail()
        );
    }

    



    @GetMapping("/find")
    public Optional<Users> findUser(@RequestParam String email) {
        return userService.findByEmail(email);
    }

    @GetMapping("/exists")
    public boolean exists(@RequestParam String email) {
        return userService.emailExists(email);
    }
}
