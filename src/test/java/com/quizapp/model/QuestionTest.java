package com.quizapp.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class QuestionTest {

    @Test
    public void testCreateQuestion() {
        Question q = new Question("What is Java?", "Language", "Coffee", "Car", "Phone", 1, "EASY");

        assertEquals("What is Java?", q.getText());
        assertEquals("Language", q.getOpt1());
        assertEquals(1, q.getCorrectOption());
        assertEquals("EASY", q.getDifficulty());
    }

    @Test
    public void testQuestionWithId() {
        Question q = new Question(5, "Test?", "A", "B", "C", "D", 2, "MEDIUM");

        assertEquals(5, q.getId());
        assertEquals("Test?", q.getText());
        assertEquals(2, q.getCorrectOption());
    }
}