package com.attraction.session17_bai02.security;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;

@SpringBootTest
class JwtTokenProviderTests {

    @Autowired
    private JwtTokenProvider tokenProvider;

    @Test
    void generatesAndValidatesToken() {
        UserDetails userDetails = User.withUsername("inventory")
                .password("password")
                .roles("STAFF")
                .build();

        String token = tokenProvider.generateToken(userDetails);

        assertEquals("inventory", tokenProvider.getUsernameFromJWT(token));
        assertTrue(tokenProvider.validateToken(token, userDetails));
    }
}

