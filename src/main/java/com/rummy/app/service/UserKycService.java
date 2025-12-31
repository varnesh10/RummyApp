package com.rummy.app.service;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.rummy.app.entity.UserKyc;
import com.rummy.app.repository.UserKycRepository;

@Service
public class UserKycService {

    private final UserKycRepository userKycRepository;

    public UserKycService(UserKycRepository userKycRepository) {
        this.userKycRepository = userKycRepository;
    }

    // ✅ CREATE KYC
    public UserKyc createKyc(UserKyc userKyc) {

        if (userKycRepository.existsByAadhaarNumber(userKyc.getAadhaarNumber())) {
            throw new RuntimeException("Aadhaar already exists");
        }

        if (userKycRepository.existsByPanNumber(userKyc.getPanNumber())) {
            throw new RuntimeException("PAN already exists");
        }

        return userKycRepository.save(userKyc);
    }

    // ✅ GET BY USER ID
    public UserKyc getByUserId(UUID userId) {
        return userKycRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("KYC not found for user"));
    }

    // ✅ VERIFY KYC
    public UserKyc verifyKyc(UUID kycId) {
        UserKyc kyc = userKycRepository.findByKycId(kycId)
                .orElseThrow(() -> new RuntimeException("KYC not found"));

        kyc.setVerified(true);
        kyc.setVerifiedAt(java.time.LocalDateTime.now());

        return userKycRepository.save(kyc);
    }
}
