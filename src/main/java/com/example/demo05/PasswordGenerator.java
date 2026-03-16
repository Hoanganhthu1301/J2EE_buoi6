package com.example.demo05;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordGenerator {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        System.out.println("user password 123456 = " + encoder.encode("123456"));
        System.out.println("admin password admin123 = " + encoder.encode("admin123"));
    }
}