package com.moodtravel.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendOtpEmail(String to, String otpCode) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(to);
            message.setSubject("Your MoodTravel OTP Code");
            message.setText("Hello,\n\nYour One-Time Password (OTP) for MoodTravel is: " + otpCode + 
                            "\n\nThis code will expire in 5 minutes.\n\nHappy Travels,\nMoodTravel India");
            
            mailSender.send(message);
            System.out.println("OTP Email sent to: " + to + " with code: " + otpCode);
        } catch (Exception e) {
            // Fallback for local development if SMTP is not configured properly
            System.err.println("Failed to send email via SMTP. Ensure application.properties is configured.");
            System.err.println("Fallback - OTP for " + to + " is: " + otpCode);
        }
    }
}
