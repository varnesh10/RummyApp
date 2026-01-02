package com.rummy.app.entity;

import jakarta.persistence.*;

@Entity
@Table(
    name = "Login",
    uniqueConstraints = {
        @UniqueConstraint(columnNames = "username")
    }
)
public class Login {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "username", nullable = false, length = 100)
    private String username;

    @Column(name = "password", nullable = false, length = 255)
    private String password;

    // ===== Constructors =====
    public Login() {
    }

    public Login(String username, String password) {
        this.username = username;
        this.password = password;
    }

    // ===== Getters & Setters =====
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
}
