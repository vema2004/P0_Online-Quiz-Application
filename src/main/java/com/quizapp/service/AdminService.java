package com.quizapp.service;

import com.quizapp.dao.QuestionDAO;
import com.quizapp.dao.UserDAO;
import com.quizapp.dao.impl.QuestionDAOImpl;
import com.quizapp.dao.impl.UserDAOImpl;
import com.quizapp.model.Question;
import com.quizapp.model.User;

import java.util.List;

public class AdminService {
    private final UserDAO userDAO = new UserDAOImpl();
    private final QuestionDAO questionDAO = new QuestionDAOImpl();

    // User management methods
    public List<User> listUsers() {
        try {
            return userDAO.findAll();
        } catch (Exception e) {
            throw new RuntimeException("Error listing users: " + e.getMessage(), e);
        }
    }

    public User getUserById(int id) {
        try {
            return userDAO.findById(id);
        } catch (Exception e) {
            throw new RuntimeException("Error getting user: " + e.getMessage(), e);
        }
    }

    public User createUser(User user) {
        try {
            // Check if username already exists
            User existing = userDAO.findByUsername(user.getUsername());
            if (existing != null) {
                throw new RuntimeException("Username already exists: " + user.getUsername());
            }
            return userDAO.create(user);
        } catch (Exception e) {
            throw new RuntimeException("Error creating user: " + e.getMessage(), e);
        }
    }

    public boolean updateUser(User u) {
        try {
            boolean success = userDAO.update(u);
            if (!success) {
                throw new RuntimeException("User not found or update failed");
            }
            return success;
        } catch (Exception e) {
            throw new RuntimeException("Error updating user: " + e.getMessage(), e);
        }
    }

    public boolean deleteUser(int id) {
        try {
            boolean success = userDAO.delete(id);
            if (!success) {
                throw new RuntimeException("User not found or delete failed");
            }
            return success;
        } catch (Exception e) {
            throw new RuntimeException("Error deleting user: " + e.getMessage(), e);
        }
    }

    // Question management methods (existing)
    public List<Question> listQuestions() {
        try {
            return questionDAO.findAll();
        } catch (Exception e) {
            throw new RuntimeException("Error listing questions: " + e.getMessage(), e);
        }
    }

    public Question addQuestion(Question q, Integer adminId) {
        try {
            return questionDAO.create(q, adminId);
        } catch (Exception e) {
            throw new RuntimeException("Error adding question: " + e.getMessage(), e);
        }
    }

    public boolean updateQuestion(Question q) {
        try {
            boolean success = questionDAO.update(q);
            if (!success) {
                throw new RuntimeException("Question not found or update failed");
            }
            return success;
        } catch (Exception e) {
            throw new RuntimeException("Error updating question: " + e.getMessage(), e);
        }
    }

    public boolean deleteQuestion(int id) {
        try {
            boolean success = questionDAO.delete(id);
            if (!success) {
                throw new RuntimeException("Question not found or delete failed");
            }
            return success;
        } catch (Exception e) {
            throw new RuntimeException("Error deleting question: " + e.getMessage(), e);
        }
    }
}