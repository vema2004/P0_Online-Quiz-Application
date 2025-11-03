
package com.quizapp.dao;

import com.quizapp.model.HighScore;

import java.util.List;

public interface HighScoreDAO {
    HighScore create(HighScore hs) throws Exception;

    List<HighScore> topN(int n) throws Exception;
}
