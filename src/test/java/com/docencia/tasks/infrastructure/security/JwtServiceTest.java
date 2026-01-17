package com.docencia.tasks.infrastructure.security;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

class JwtServiceTest {

    private JwtService jwtService;
    // 32 chars long secret
    private final String secret = "12345678901234567890123456789012";
    private final long expiration = 60;

    @BeforeEach
    void setUp() {
        jwtService = new JwtService(secret, expiration);
    }

    @Test
    void generateToken_shouldGenerateValidToken() {
        String username = "testuser";
        String token = jwtService.generateToken(username);

        assertNotNull(token);
        assertFalse(token.isEmpty());

        String extractedUser = jwtService.extractUsername(token);
        assertEquals(username, extractedUser);
        assertTrue(jwtService.isValid(token));
    }

    @Test
    void isTokenValid_shouldReturnTrueForValidUser() {
        String username = "testuser";
        String token = jwtService.generateToken(username);

        UserDetails userDetails = new User(username, "password", Collections.emptyList());

        assertTrue(jwtService.isTokenValid(token, userDetails));
    }

    @Test
    void isTokenValid_shouldReturnFalseForInvalidUser() {
        String username = "testuser";
        String token = jwtService.generateToken(username);

        UserDetails userDetails = new User("otheruser", "password", Collections.emptyList());

        assertFalse(jwtService.isTokenValid(token, userDetails));
    }

    @Test
    void isValid_shouldReturnFalseForInvalidToken() {
        assertFalse(jwtService.isValid("invalid.token.here"));
    }
}
