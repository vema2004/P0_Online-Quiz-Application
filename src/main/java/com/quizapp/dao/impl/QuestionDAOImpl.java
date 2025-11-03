package com.quizapp.dao.impl;

import com.quizapp.dao.QuestionDAO;
import com.quizapp.model.Question;
import com.quizapp.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class QuestionDAOImpl implements QuestionDAO {

    @Override
    public Question create(Question q, Integer createdBy) throws Exception {
        String sql = "INSERT INTO questions (question_text, option1, option2, option3, option4, correct_option, difficulty, created_by) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, q.getText());
            ps.setString(2, q.getOpt1());
            ps.setString(3, q.getOpt2());
            ps.setString(4, q.getOpt3());
            ps.setString(5, q.getOpt4());
            ps.setInt(6, q.getCorrectOption());
            ps.setString(7, q.getDifficulty());
            if (createdBy == null)
                ps.setNull(8, Types.INTEGER);
            else
                ps.setInt(8, createdBy);
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) q.setId(rs.getInt(1));
            }
            return q;
        }
    }

    @Override
    public List<Question> findByDifficulty(String difficulty) throws Exception {
        String sql = "SELECT * FROM questions WHERE difficulty = ?";
        List<Question> list = new ArrayList<>();
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, difficulty);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Question q = new Question();
                    q.setId(rs.getInt("id"));
                    q.setText(rs.getString("question_text"));
                    q.setOpt1(rs.getString("option1"));
                    q.setOpt2(rs.getString("option2"));
                    q.setOpt3(rs.getString("option3"));
                    q.setOpt4(rs.getString("option4"));
                    q.setCorrectOption(rs.getInt("correct_option"));
                    q.setDifficulty(rs.getString("difficulty"));
                    list.add(q);
                }
            }
        }
        return list;
    }

    @Override
    public List<Question> findAll() throws Exception {
        String sql = "SELECT * FROM questions";
        List<Question> list = new ArrayList<>();
        try (Connection con = DBUtil.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Question q = new Question();
                q.setId(rs.getInt("id"));
                q.setText(rs.getString("question_text"));
                q.setOpt1(rs.getString("option1"));
                q.setOpt2(rs.getString("option2"));
                q.setOpt3(rs.getString("option3"));
                q.setOpt4(rs.getString("option4"));
                q.setCorrectOption(rs.getInt("correct_option"));
                q.setDifficulty(rs.getString("difficulty"));
                list.add(q);
            }
        }
        return list;
    }

    @Override
    public boolean update(Question q) throws Exception {
        String sql = "UPDATE questions SET question_text=?, option1=?, option2=?, option3=?, option4=?, correct_option=?, difficulty=? WHERE id=?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, q.getText());
            ps.setString(2, q.getOpt1());
            ps.setString(3, q.getOpt2());
            ps.setString(4, q.getOpt3());
            ps.setString(5, q.getOpt4());
            ps.setInt(6, q.getCorrectOption());
            ps.setString(7, q.getDifficulty());
            ps.setInt(8, q.getId());
            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0; // FIXED: Return actual success status
        }
    }

    @Override
    public boolean delete(int id) throws Exception {
        String sql = "DELETE FROM questions WHERE id=?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0; // FIXED: Return actual success status
        }
    }
}
