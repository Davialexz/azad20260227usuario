package com.azad.azad20260227usuario.security;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class GeneratePassword {

    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String rawPassword = "1234";
        String encoded = encoder.encode(rawPassword);
        System.out.println(encoded);
    }
}