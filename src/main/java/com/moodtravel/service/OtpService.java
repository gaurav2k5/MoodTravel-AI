package com.moodtravel.service;

import com.moodtravel.model.OtpToken;
import com.moodtravel.repository.OtpRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

@Service
public class OtpService {

    @Autowired
    private OtpRepository otpRepository;

    @Autowired
    private EmailService emailService;

    @Transactional
    public void generateAndSendOtp(String email, String pendingFullName) {
        // Delete any existing OTP for this email
        otpRepository.deleteByEmail(email);

        // Generate 6 digit OTP
        String otpCode = String.format("%06d", new Random().nextInt(999999));

        // Create new token, expires in 5 minutes
        OtpToken token = new OtpToken(email, otpCode, LocalDateTime.now().plusMinutes(5), pendingFullName);
        otpRepository.save(token);

        // Send email
        emailService.sendOtpEmail(email, otpCode);
    }

    @Transactional
    public boolean verifyOtp(String email, String otpCode) {
        Optional<OtpToken> tokenOpt = otpRepository.findByEmail(email);

        if (tokenOpt.isPresent()) {
            OtpToken token = tokenOpt.get();
            if (token.getOtpCode().equals(otpCode) && !token.isExpired()) {
                otpRepository.delete(token); // OTP is single use
                return true;
            }
        }
        return false;
    }

    public String getPendingNameForEmail(String email) {
        return otpRepository.findByEmail(email)
                .map(OtpToken::getPendingFullName)
                .orElse(null);
    }
}
