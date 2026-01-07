package com.rummy.app.service;

import org.springframework.stereotype.Service;

import com.rummy.app.Util.JwtUtil;

@Service
public class JwtService {

    public String generateToken(String username) {
        return JwtUtil.generateToken(username);
    }
}