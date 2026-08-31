package com.moodtravel.controller;

import com.moodtravel.model.User;
import com.moodtravel.service.OtpService;
import com.moodtravel.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.UUID;

/**
 * Handles OTP-based user registration, login, and logout.
 */
@Controller
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private OtpService otpService;

    @Autowired
    private UserDetailsService userDetailsService;

    // ---- Login ----

    @GetMapping("/login")
    public String loginPage(
            @RequestParam(required = false) String step,
            @RequestParam(required = false) String email,
            @RequestParam(required = false) String error,
            @RequestParam(required = false) String logout,
            Model model) {

        if (error != null) {
            model.addAttribute("errorMsg", error);
        }
        if (logout != null) {
            model.addAttribute("logoutMsg", "You have been logged out successfully.");
        }
        
        model.addAttribute("step", step != null ? step : "email");
        if (email != null) {
            model.addAttribute("email", email);
        }
        return "login";
    }

    @PostMapping("/login/request-otp")
    public String requestLoginOtp(@RequestParam String email, RedirectAttributes redirectAttributes) {
        String lowerEmail = email.trim().toLowerCase();
        // Check if user exists
        if (userService.findByEmail(lowerEmail).isEmpty()) {
            redirectAttributes.addAttribute("error", "No account found with this email. Please register.");
            return "redirect:/login";
        }
        
        // Generate and send OTP
        otpService.generateAndSendOtp(lowerEmail, null);
        
        redirectAttributes.addAttribute("step", "verify");
        redirectAttributes.addAttribute("email", lowerEmail);
        return "redirect:/login";
    }

    @PostMapping("/login/verify-otp")
    public String verifyLoginOtp(@RequestParam String email, 
                                 @RequestParam String otp, 
                                 HttpServletRequest request,
                                 RedirectAttributes redirectAttributes) {
        String lowerEmail = email.trim().toLowerCase();
        
        if (otpService.verifyOtp(lowerEmail, otp.trim())) {
            authenticateUser(lowerEmail, request);
            return "redirect:/dashboard";
        } else {
            redirectAttributes.addAttribute("error", "Invalid or expired OTP.");
            redirectAttributes.addAttribute("step", "verify");
            redirectAttributes.addAttribute("email", lowerEmail);
            return "redirect:/login";
        }
    }

    // ---- Register ----

    @GetMapping("/register")
    public String registerPage(
            @RequestParam(required = false) String step,
            @RequestParam(required = false) String email,
            @RequestParam(required = false) String error,
            Model model) {
            
        if (error != null) {
            model.addAttribute("errorMsg", error);
        }
        
        model.addAttribute("step", step != null ? step : "email");
        if (email != null) {
            model.addAttribute("email", email);
        }
        return "register";
    }

    @PostMapping("/register/request-otp")
    public String requestRegisterOtp(@RequestParam String fullName, 
                                     @RequestParam String email, 
                                     RedirectAttributes redirectAttributes) {
        String lowerEmail = email.trim().toLowerCase();
        
        if (userService.findByEmail(lowerEmail).isPresent()) {
            redirectAttributes.addAttribute("error", "An account with this email already exists.");
            return "redirect:/register";
        }

        // Generate and send OTP, saving pending name
        otpService.generateAndSendOtp(lowerEmail, fullName.trim());
        
        redirectAttributes.addAttribute("step", "verify");
        redirectAttributes.addAttribute("email", lowerEmail);
        return "redirect:/register";
    }

    @PostMapping("/register/verify-otp")
    public String verifyRegisterOtp(@RequestParam String email, 
                                    @RequestParam String otp, 
                                    HttpServletRequest request,
                                    RedirectAttributes redirectAttributes) {
        String lowerEmail = email.trim().toLowerCase();
        
        String pendingName = otpService.getPendingNameForEmail(lowerEmail);
        
        if (otpService.verifyOtp(lowerEmail, otp.trim())) {
            // Register user with random dummy password
            String dummyPassword = UUID.randomUUID().toString();
            String nameToUse = pendingName != null ? pendingName : "Traveller";
            
            userService.registerUser(nameToUse, lowerEmail, dummyPassword);
            
            // Log them in immediately
            authenticateUser(lowerEmail, request);
            
            return "redirect:/dashboard";
        } else {
            redirectAttributes.addAttribute("error", "Invalid or expired OTP.");
            redirectAttributes.addAttribute("step", "verify");
            redirectAttributes.addAttribute("email", lowerEmail);
            return "redirect:/register";
        }
    }

    private void authenticateUser(String email, HttpServletRequest request) {
        UserDetails userDetails = userDetailsService.loadUserByUsername(email);
        Authentication authentication = new UsernamePasswordAuthenticationToken(
                userDetails, null, userDetails.getAuthorities());

        SecurityContext context = SecurityContextHolder.getContext();
        context.setAuthentication(authentication);

        HttpSession session = request.getSession(true);
        session.setAttribute(HttpSessionSecurityContextRepository.SPRING_SECURITY_CONTEXT_KEY, context);
    }
}
