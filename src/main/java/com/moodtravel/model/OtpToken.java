package com.moodtravel.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "otp_tokens")
public class OtpToken {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String otpCode;

    @Column(nullable = false)
    private LocalDateTime expiryTime;

    // Optional: store the user's name if they are in the process of registering
    private String pendingFullName;

    public OtpToken() {}

    public OtpToken(String email, String otpCode, LocalDateTime expiryTime, String pendingFullName) {
        this.email = email;
        this.otpCode = otpCode;
        this.expiryTime = expiryTime;
        this.pendingFullName = pendingFullName;
    }

    public boolean isExpired() {
        return LocalDateTime.now().isAfter(expiryTime);
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getOtpCode() { return otpCode; }
    public void setOtpCode(String otpCode) { this.otpCode = otpCode; }

    public LocalDateTime getExpiryTime() { return expiryTime; }
    public void setExpiryTime(LocalDateTime expiryTime) { this.expiryTime = expiryTime; }

    public String getPendingFullName() { return pendingFullName; }
    public void setPendingFullName(String pendingFullName) { this.pendingFullName = pendingFullName; }
}
