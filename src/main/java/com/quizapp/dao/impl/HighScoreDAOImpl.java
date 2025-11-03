
package com.quizapp.dao.impl;

import com.quizapp.dao.HighScoreDAO;
import com.quizapp.model.HighScore;
import com.quizapp.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class HighScoreDAOImpl implements HighScoreDAO {

    @Override
    public HighScore create(HighScore hs) throws Exception {
        String sql = "INSERT INTO highscores (user_id, score) VALUES (?, ?)";
        try (Connection con = DBUtil.getConnection(); PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, hs.getUserId());
            ps.setInt(2, hs.getScore());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) hs.setId(rs.getInt(1));
            }
            return hs;
        }
    }

    @Override
    public List<HighScore> topN(int n) throws Exception {
        String sql = "SELECT * FROM highscores ORDER BY score DESC, played_at ASC LIMIT ?";
        List<HighScore> list = new ArrayList<>();
        try (Connection con = DBUtil.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, n);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    HighScore h = new HighScore();
                    h.setId(rs.getInt("id"));
                    h.setUserId(rs.getInt("user_id"));
                    h.setScore(rs.getInt("score"));
                    h.setPlayedAt(rs.getTimestamp("played_at"));
                    list.add(h);
                }
            }
        }
        return list;
    }
}
