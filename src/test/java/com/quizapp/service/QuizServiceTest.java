package com.quizapp.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class QuizServiceTest {

    private QuizService quizService = new QuizService();

    @Test
    public void testPlayQuizWithNoQuestions() {
        int score = quizService.playQuiz(1, "INVALID");
        assertEquals(0, score);
    }

    @Test
    public void testShowTop3DoesNotCrash() {
        assertDoesNotThrow(() -> quizService.showTop3());
    }
}