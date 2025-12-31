package com.rummy.app.controller;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.rummy.app.entity.UserKyc;
import com.rummy.app.service.UserKycService;

@RestController
@RequestMapping("/api/kyc")
public class UserKycController {

    private final UserKycService userKycService;

    public UserKycController(UserKycService userKycService) {
        this.userKycService = userKycService;
    }

    // ✅ CREATE KYC
    @PostMapping("/create")
    public ResponseEntity<UserKyc> createKyc(@RequestBody UserKyc userKyc) {
        return new ResponseEntity<>(userKycService.createKyc(userKyc), HttpStatus.CREATED);
    }

    // ✅ GET KYC BY USER ID
    @GetMapping("/user/{userId}")
    public ResponseEntity<UserKyc> getByUserId(@PathVariable UUID userId) {
        return ResponseEntity.ok(userKycService.getByUserId(userId));
    }

    // ✅ VERIFY KYC
    @PutMapping("/verify/{kycId}")
    public ResponseEntity<UserKyc> verifyKyc(@PathVariable UUID kycId) {
        return ResponseEntity.ok(userKycService.verifyKyc(kycId));
    }
}
