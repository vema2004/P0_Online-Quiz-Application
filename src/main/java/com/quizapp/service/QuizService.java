
package com.quizapp.service;

import com.quizapp.dao.HighScoreDAO;
import com.quizapp.dao.QuestionDAO;
import com.quizapp.dao.impl.HighScoreDAOImpl;
import com.quizapp.dao.impl.QuestionDAOImpl;
import com.quizapp.dao.impl.UserDAOImpl;
import com.quizapp.model.HighScore;
import com.quizapp.model.Question;
import com.quizapp.model.User;

import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class QuizService {
    private final QuestionDAO questionDAO = new QuestionDAOImpl();
    private final HighScoreDAO highScoreDAO = new HighScoreDAOImpl();
    private final UserDAOImpl userDAO = new UserDAOImpl();

    public int playQuiz(int userId, String difficulty) {
        try {
            List<Question> questions = questionDAO.findByDifficulty(difficulty);
            if (questions.isEmpty()) {
                System.out.println("No questions for difficulty: " + difficulty);
                return 0;
            }
            Collections.shuffle(questions);
            int limit = Math.min(15, questions.size());
            Scanner sc = new Scanner(System.in);
            int score = 0;
            System.out.println("Starting quiz — difficulty: " + difficulty + ", questions: " + limit);
            for (int i = 0; i < limit; i++) {
                Question q = questions.get(i);
                System.out.println("\nQ" + (i + 1) + ": " + q.getText());
                System.out.println("1) " + q.getOpt1());
                System.out.println("2) " + q.getOpt2());
                System.out.println("3) " + q.getOpt3());
                System.out.println("4) " + q.getOpt4());
                System.out.print("Your answer (1-4): ");
                int ans;
                try {
                    ans = Integer.parseInt(sc.nextLine().trim());
                } catch (Exception e) {
                    ans = -1;
                }
                boolean correct = (ans == q.getCorrectOption());
                if (correct) {
                    score += 1;
                } else {
                    if ("MEDIUM".equalsIgnoreCase(difficulty)) score -= 1;
                    else if ("HARD".equalsIgnoreCase(difficulty)) score -= 2;
                }
            }
            HighScore hs = new HighScore(userId, score);
            highScoreDAO.create(hs);
            System.out.println("Quiz finished. Your score: " + score);
            return score;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public void showTop3() {
        try {
            java.util.List<HighScore> top = highScoreDAO.topN(3);
            System.out.println("\n--- Top 3 Highscores ---");
            for (HighScore h : top) {
                User u = userDAO.findById(h.getUserId());
                String uname = (u != null ? u.getUsername() : "unknown");
                System.out.println(uname + " => " + h.getScore());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
