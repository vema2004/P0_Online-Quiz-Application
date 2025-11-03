
package com.quizapp.dao;

import com.quizapp.model.Question;

import java.util.List;

public interface QuestionDAO {
    Question create(Question q, Integer createdBy) throws Exception;

    List<Question> findByDifficulty(String difficulty) throws Exception;

    List<Question> findAll() throws Exception;

    boolean update(Question q) throws Exception;

    boolean delete(int id) throws Exception;
}
