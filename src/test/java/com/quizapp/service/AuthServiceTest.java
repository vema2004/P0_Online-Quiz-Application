package com.quizapp.service;

import com.quizapp.model.User;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AuthServiceTest {

    private AuthService authService = new AuthService();

    @Test
    public void testLoginWithWrongPassword() {
        User result = authService.login("admin", "wrongpassword");
        assertNull(result);
    }

    @Test
    public void testLoginWithNonExistingUser() {
        User result = authService.login("nonexistentuser", "anypass");
        assertNull(result);
    }
}