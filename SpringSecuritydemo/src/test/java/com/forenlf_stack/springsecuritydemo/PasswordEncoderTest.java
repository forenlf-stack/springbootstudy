package com.forenlf_stack.springsecuritydemo;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.testng.annotations.Test;

public class PasswordEncoderTest {
    @Test
    public void encodePwd() {
        String password = "123";
        BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
        String encryptedPassword = passwordEncoder.encode(password);
        passwordEncoder.matches(password, encryptedPassword);
        System.out.println(encryptedPassword);
    }
}