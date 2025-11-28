package com.andrey.tcc.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

public class PasswordUtil {
    private static final PasswordEncoder ENCODER = new BCryptPasswordEncoder();
    public static String hash(String raw) {
        return ENCODER.encode(raw);
    }
    public static boolean matches(String raw, String hashed) {
        return ENCODER.matches(raw, hashed);
    }
}
