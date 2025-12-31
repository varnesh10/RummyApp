package com.rummy.app.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;

@Entity
@Table(name = "users")
public class Users {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    private String mobile;
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private UserStatus status;

    @Enumerated(EnumType.STRING)
    @Column(name = "kyc_status")
    private KycStatus kycStatus;

    // 🔹 Auto-set when record is created
    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    // 🔹 Set manually (for login time)
    @Column(name = "last_login")
    private LocalDateTime lastLogin;

    // ===== Getters =====
    public Long getId() { return id; }
    public String getUsername() { return username; }
    public String getMobile() { return mobile; }
    public String getEmail() { return email; }
    public UserStatus getStatus() { return status; }
    public KycStatus getKycStatus() { return kycStatus; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getLastLogin() { return lastLogin; }

    // ===== Setters =====
    public void setId(Long id) { this.id = id; }
    public void setUsername(String username) { this.username = username; }
    public void setMobile(String mobile) { this.mobile = mobile; }
    public void setEmail(String email) { this.email = email; }
    public void setStatus(UserStatus status) { this.status = status; }
    public void setKycStatus(KycStatus kycStatus) { this.kycStatus = kycStatus; }
    public void setLastLogin(LocalDateTime lastLogin) { this.lastLogin = lastLogin; }
}
