package com.quizapp.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UserTest {

    @Test
    public void testCreateUser() {
        User user = new User("john", "pass123", "USER");
        assertEquals("john", user.getUsername());
        assertEquals("pass123", user.getPassword());
        assertEquals("USER", user.getRole());
    }

    @Test
    public void testUserGettersSetters() {
        User user = new User();
        user.setId(1);
        user.setUsername("alice");
        user.setPassword("secret");
        user.setRole("ADMIN");

        assertEquals(1, user.getId());
        assertEquals("alice", user.getUsername());
        assertEquals("secret", user.getPassword());
        assertEquals("ADMIN", user.getRole());
    }
}