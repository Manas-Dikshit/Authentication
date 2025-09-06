package com.example.Login_System.service;

import com.example.Login_System.entity.PasswordResetToken;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
public class PasswordResetService {

    @Autowired
    private PasswordResetTokenRepository tokenRepo;

    public PasswordResetToken createToken(String email) {
        PasswordResetToken token = new PasswordResetToken();
        token.setEmail(email);
        token.setToken(UUID.randomUUID().toString());
        token.setExpiry(LocalDateTime.now().plusHours(1));
        tokenRepo.save(token);
        return token;
    }

    public Optional<PasswordResetToken> validateToken(String tokenStr) {
        Optional<PasswordResetToken> tokenOpt = tokenRepo.findByToken(tokenStr);
        if (tokenOpt.isPresent()) {
            PasswordResetToken token = tokenOpt.get();
            if (!token.isUsed() && token.getExpiry().isAfter(LocalDateTime.now())) {
                return tokenOpt;
            }
        }
        return Optional.empty();
    }
}