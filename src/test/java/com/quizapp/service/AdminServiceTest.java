package com.quizapp.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AdminServiceTest {

    private AdminService adminService = new AdminService();

    @Test
    public void testListUsersDoesNotCrash() {
        assertDoesNotThrow(() -> adminService.listUsers());
    }

    @Test
    public void testListQuestionsDoesNotCrash() {
        assertDoesNotThrow(() -> adminService.listQuestions());
    }
}