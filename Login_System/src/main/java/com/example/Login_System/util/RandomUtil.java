package com.example.Login_System.util;

import java.security.SecureRandom;
import java.util.Base64;
import java.util.UUID;

public class RandomUtil {

    private static final SecureRandom random = new SecureRandom();

    // Generate a random UUID token
    public static String generateToken() {
        return UUID.randomUUID().toString();
    }

    // Generate a random numeric OTP of given length
    public static String generateOtp(int length) {
        String digits = "0123456789";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            sb.append(digits.charAt(random.nextInt(digits.length())));
        }
        return sb.toString();
    }

    // Generate a secure random secret key (useful for JWT secret generation)
    public static String generateSecureKey() {
        byte[] key = new byte[32]; // 256-bit key
        random.nextBytes(key);
        return Base64.getEncoder().encodeToString(key);
    }
}
