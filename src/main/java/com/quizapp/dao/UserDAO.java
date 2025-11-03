
package com.quizapp.dao;

import com.quizapp.model.User;

import java.util.List;

public interface UserDAO {
    User findByUsername(String username) throws Exception;

    User findById(int id) throws Exception;

    User create(User user) throws Exception;

    List<User> findAll() throws Exception;

    boolean update(User user) throws Exception;

    boolean delete(int id) throws Exception;
}
