package com.quizapp.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class HighScoreTest {

    @Test
    public void testCreateHighScore() {
        HighScore hs = new HighScore(101, 85);

        assertEquals(101, hs.getUserId());
        assertEquals(85, hs.getScore());
    }

    @Test
    public void testHighScoreSetters() {
        HighScore hs = new HighScore();
        hs.setId(1);
        hs.setUserId(102);
        hs.setScore(90);

        assertEquals(1, hs.getId());
        assertEquals(102, hs.getUserId());
        assertEquals(90, hs.getScore());
    }
}