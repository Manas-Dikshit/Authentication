package com.example.Login_System.service;

import com.example.Login_System.dto.*;
import com.example.Login_System.entity.*;
import com.example.Login_System.repository.*;
import com.example.Login_System.security.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@Service
public class AuthService {

    @Autowired private UnifiedRepository userRepo;

    @Autowired private PasswordEncoder passwordEncoder;
    @Autowired private JwtUtils jwtUtils;
    @Autowired private EmailService emailService;

    // --- Signup ---
    public ResponseEntity<?> signup(SignupRequest req) {
        // Validate password strength
        if (!com.example.Login_System.util.PasswordValidator.isValid(req.password)) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Password must be at least 8 characters and contain uppercase, lowercase, and a number"));
        }

        // Students
        if (req.role.equalsIgnoreCase("STUDENT")) {
            if (studentRepo.existsByEmail(req.email)) {
                return ResponseEntity.badRequest().body(Map.of("message", "Email already registered"));
            }
            StudentAuth s = new StudentAuth();
            s.setName(req.fullName);
            s.setEmail(req.email);
            s.setPhoneNumber(req.phoneNumber);
            s.setDepartment(req.department);
            s.setCollegeId(req.collegeId);
            s.setPassword(passwordEncoder.encode(req.password));
            studentRepo.save(s);
            return ResponseEntity.ok(Map.of("message", "Student registered successfully"));
        }

        // Admins
        if (req.role.equalsIgnoreCase("ADMIN")) {
            Optional<AdminMaster> master = adminMasterRepo.findByEmail(req.email);
            if (master.isEmpty()) {
                return ResponseEntity.badRequest().body(Map.of("message", "Admin not found in master list"));
            }
            if (userRepo.existsByEmail(req.email)) {
                return ResponseEntity.badRequest().body(Map.of("message", "Email already registered"));
            }
            User u = new User();
            u.setName(req.fullName);
            u.setEmail(req.email);
            u.setPhoneNumber(req.phoneNumber);
            u.setDepartment(req.department);
            u.setCollegeId(req.collegeId);
            u.setRole("ROLE_ADMIN");
            u.setPassword(passwordEncoder.encode(req.password));
            userRepo.save(u);
            return ResponseEntity.ok(Map.of("message", "Admin registered successfully"));
        }

        // Faculties
        if (req.role.equalsIgnoreCase("FACULTY")) {
            Optional<FacultyMaster> master = facultyMasterRepo.findByEmail(req.email);
            if (master.isEmpty()) {
                return ResponseEntity.badRequest().body(Map.of("message", "Faculty not found in master list"));
            }
            if (userRepo.existsByEmail(req.email)) {
                return ResponseEntity.badRequest().body(Map.of("message", "Email already registered"));
            }
            User u = new User();
            u.setName(req.fullName);
            u.setEmail(req.email);
            u.setPhoneNumber(req.phoneNumber);
            u.setDepartment(req.department);
            u.setCollegeId(req.collegeId);
            u.setRole("ROLE_FACULTY");
            u.setPassword(passwordEncoder.encode(req.password));
            userRepo.save(u);
            return ResponseEntity.ok(Map.of("message", "Faculty registered successfully"));
        }

        return ResponseEntity.badRequest().body(Map.of("message", "Invalid role"));
    }


    // --- Login ---
    public ResponseEntity<?> login(LoginRequest req) {
        Optional<User> uOpt = userRepo.findByEmail(req.email);
        if (uOpt.isPresent() && passwordEncoder.matches(req.password, uOpt.get().getPassword())) {
            String token = jwtUtils.generateJwtToken(req.email);
            return ResponseEntity.ok(Map.of(
                    "token", token,
                    "user", Map.of("email", uOpt.get().getEmail(),
                            "name", uOpt.get().getName(),
                            "role", uOpt.get().getRole())
            ));
        }

        Optional<StudentAuth> sOpt = studentRepo.findByEmail(req.email);
        if (sOpt.isPresent() && passwordEncoder.matches(req.password, sOpt.get().getPassword())) {
            String token = jwtUtils.generateJwtToken(req.email);
            return ResponseEntity.ok(Map.of(
                    "token", token,
                    "user", Map.of("email", sOpt.get().getEmail(),
                            "name", sOpt.get().getName(),
                            "role", "ROLE_STUDENT")
            ));
        }

        return ResponseEntity.status(401).body(Map.of("message", "Invalid credentials"));
    }

    // --- Forgot Password ---
    public ResponseEntity<?> forgotPassword(ForgotPasswordRequest req) {
        String email = req.email;
        boolean exists = userRepo.existsByEmail(email) || studentRepo.existsByEmail(email);
        if (!exists) {
            // For security, return success anyway
            return ResponseEntity.ok(Map.of("message", "If the email exists, a reset link has been sent"));
        }

        String token = UUID.randomUUID().toString();
        PasswordResetToken prt = new PasswordResetToken();
        prt.setEmail(email);
        prt.setToken(token);
        prt.setExpiry(LocalDateTime.now().plusHours(1));
        tokenRepo.save(prt);

        String resetLink = "http://localhost:5500/reset-password.html?token=" + token + "&email=" + email;
        emailService.sendEmail(email, "Password Reset", "Click the link to reset your password: " + resetLink);

        return ResponseEntity.ok(Map.of("message", "If the email exists, a reset link has been sent"));
    }

    // --- Reset Password ---
    public ResponseEntity<?> resetPassword(ResetPasswordRequest req) {
        Optional<PasswordResetToken> tokenOpt = tokenRepo.findByToken(req.token);
        if (tokenOpt.isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("message", "Invalid token"));
        }

        PasswordResetToken token = tokenOpt.get();
        if (token.isUsed() || token.getExpiry().isBefore(LocalDateTime.now())) {
            return ResponseEntity.badRequest().body(Map.of("message", "Token expired or already used"));
        }

        String email = token.getEmail();
        userRepo.findByEmail(email).ifPresent(u -> {
            u.setPassword(passwordEncoder.encode(req.newPassword));
            userRepo.save(u);
        });

        studentRepo.findByEmail(email).ifPresent(s -> {
            s.setPassword(passwordEncoder.encode(req.newPassword));
            studentRepo.save(s);
        });

        token.setUsed(true);
        tokenRepo.save(token);

        return ResponseEntity.ok(Map.of("message", "Password reset successful"));
    }
}
