
package com.quizapp;

import com.quizapp.model.Question;
import com.quizapp.model.User;
import com.quizapp.service.AdminService;
import com.quizapp.service.AuthService;
import com.quizapp.service.QuizService;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static final AuthService auth = new AuthService();
    private static final AdminService admin = new AdminService();
    private static final QuizService quiz = new QuizService();
    private static final Scanner sc = new Scanner(System.in);
    private static User current = null;

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- Quiz App ---");
            System.out.println("1) Login");
            System.out.println("2) Register");
            System.out.println("3) View Highscore");
            System.out.println("4) Exit");
            System.out.print("Choose: ");
            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1": doLogin(); break;
                case "2": doRegister(); break;
                case "3": quiz.showTop3(); break;
                case "4": System.out.println("Bye"); System.exit(0);
                default: System.out.println("Invalid");
            }
        }
    }

    private static void doLogin() {
        System.out.print("Username: "); String u = sc.nextLine().trim();
        System.out.print("Password: "); String p = sc.nextLine().trim();
        current = auth.login(u,p);
        if (current == null) { System.out.println("Login failed"); return; }
        System.out.println("Logged in as: " + current.getRole());
        if ("ADMIN".equalsIgnoreCase(current.getRole())) adminMenu();
        else userMenu();
    }

    private static void doRegister() {
        System.out.print("Choose username: "); String u = sc.nextLine().trim();
        System.out.print("Choose password: "); String p = sc.nextLine().trim();
        try { auth.register(u,p); System.out.println("Registered. You can now login."); } catch (Exception e) { System.out.println("Error: " + e.getMessage()); }
    }

    private static void adminMenu() {
        while (true) {
            System.out.println("\n--- Admin Menu ---");
            System.out.println("1) Manage Users");
            System.out.println("2) Manage Questions");
            System.out.println("3) Logout");
            System.out.print("Choose: ");
            String c = sc.nextLine().trim();
            try {
                if ("1".equals(c)) manageUsers();
                else if ("2".equals(c)) manageQuestions();
                else if ("3".equals(c)) { current = null; break; }
                else System.out.println("Invalid");
            } catch (Exception e) { e.printStackTrace(); }
        }
    }

    private static void manageUsers() throws Exception {
        while (true) {
            System.out.println("\n--- User Management ---");
            System.out.println("1) List All Users");
            System.out.println("2) Add User");
            System.out.println("3) Update User");
            System.out.println("4) Delete User");
            System.out.println("5) Back");
            System.out.print("Choose: ");
            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1":
                    listAllUsers();
                    break;
                case "2":
                    addUser();
                    break;
                case "3":
                    updateUser();
                    break;
                case "4":
                    deleteUser();
                    break;
                case "5":
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    private static void listAllUsers() throws Exception {
        System.out.println("\n--- All Users ---");
        admin.listUsers().forEach(System.out::println);
    }

    private static void addUser() throws Exception {
        System.out.println("\n--- Add New User ---");
        System.out.print("Username: ");
        String username = sc.nextLine().trim();
        System.out.print("Password: ");
        String password = sc.nextLine().trim();
        System.out.print("Role (ADMIN/USER): ");
        String role = sc.nextLine().trim().toUpperCase();

        if (!role.equals("ADMIN") && !role.equals("USER")) {
            System.out.println("Error: Role must be ADMIN or USER");
            return;
        }

        try {
            User newUser = new User(username, password, role);
            // We need to add a create method in AdminService
            admin.createUser(newUser);
            System.out.println("User added successfully!");
        } catch (Exception e) {
            System.out.println("Error adding user: " + e.getMessage());
        }
    }

    private static void updateUser() throws Exception {
        System.out.println("\n--- Update User ---");
        System.out.print("Enter user ID to update: ");
        try {
            int userId = Integer.parseInt(sc.nextLine().trim());

            // First, get the existing user to show current values
            User existingUser = admin.getUserById(userId);
            if (existingUser == null) {
                System.out.println("Error: User not found with ID: " + userId);
                return;
            }

            System.out.println("Current user: " + existingUser);
            System.out.println("Leave field blank to keep current value");

            System.out.print("New username [" + existingUser.getUsername() + "]: ");
            String username = sc.nextLine().trim();
            if (username.isEmpty()) {
                username = existingUser.getUsername();
            }

            System.out.print("New password [***]: ");
            String password = sc.nextLine().trim();
            if (password.isEmpty()) {
                password = existingUser.getPassword();
            }

            System.out.print("New role [" + existingUser.getRole() + "]: ");
            String role = sc.nextLine().trim().toUpperCase();
            if (role.isEmpty()) {
                role = existingUser.getRole();
            } else if (!role.equals("ADMIN") && !role.equals("USER")) {
                System.out.println("Error: Role must be ADMIN or USER");
                return;
            }

            User updatedUser = new User(userId, username, password, role);
            boolean success = admin.updateUser(updatedUser);
            if (success) {
                System.out.println("User updated successfully!");
            } else {
                System.out.println("Failed to update user!");
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid number for ID.");
        }
    }

    private static void deleteUser() throws Exception {
        System.out.println("\n--- Delete User ---");
        System.out.print("Enter user ID to delete: ");
        try {
            int userId = Integer.parseInt(sc.nextLine().trim());

            // Show user info before deletion
            User user = admin.getUserById(userId);
            if (user == null) {
                System.out.println("Error: User not found with ID: " + userId);
                return;
            }

            System.out.println("User to delete: " + user);
            System.out.print("Are you sure you want to delete this user? (y/n): ");
            String confirm = sc.nextLine().trim();

            if (confirm.equalsIgnoreCase("y")) {
                boolean success = admin.deleteUser(userId);
                if (success) {
                    System.out.println("User deleted successfully!");
                } else {
                    System.out.println("Failed to delete user!");
                }
            } else {
                System.out.println("Deletion cancelled.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid number for ID.");
        }
    }

    private static void manageQuestions() throws Exception {
        while (true) {
            System.out.println("\n--- Question Management ---");
            System.out.println("1) List All Questions");
            System.out.println("2) Add Question");
            System.out.println("3) Update Question");
            System.out.println("4) Delete Question");
            System.out.println("5) Back");
            System.out.print("Choose: ");
            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1":
                    listAllQuestions();
                    break;
                case "2":
                    addQuestion();
                    break;
                case "3":
                    updateQuestion();
                    break;
                case "4":
                    deleteQuestion();
                    break;
                case "5":
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    private static void listAllQuestions() throws Exception {
        System.out.println("\n--- All Questions ---");
        List<Question> questions = admin.listQuestions();
        if (questions.isEmpty()) {
            System.out.println("No questions found.");
        } else {
            for (Question q : questions) {
                System.out.println(q.toString());
            }
        }
    }

    private static void addQuestion() throws Exception {
        System.out.println("\n--- Add New Question ---");
        System.out.print("Question text: ");
        String text = sc.nextLine();
        System.out.print("Option 1: ");
        String o1 = sc.nextLine();
        System.out.print("Option 2: ");
        String o2 = sc.nextLine();
        System.out.print("Option 3: ");
        String o3 = sc.nextLine();
        System.out.print("Option 4: ");
        String o4 = sc.nextLine();
        System.out.print("Correct option (1-4): ");
        int co = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Difficulty (EASY/MEDIUM/HARD): ");
        String diff = sc.nextLine().trim().toUpperCase();

        try {
            Question q = new Question(text, o1, o2, o3, o4, co, diff);
            admin.addQuestion(q, current.getId());
            System.out.println("Question added successfully!");
        } catch (Exception e) {
            System.out.println("Error adding question: " + e.getMessage());
        }
    }

    private static void updateQuestion() throws Exception {
        System.out.println("\n--- Update Question ---");
        System.out.print("Enter question ID to update: ");
        try {
            int questionId = Integer.parseInt(sc.nextLine().trim());

            // First, get the existing question to show current values
            List<Question> allQuestions = admin.listQuestions();
            Question existingQuestion = null;
            for (Question q : allQuestions) {
                if (q.getId() == questionId) {
                    existingQuestion = q;
                    break;
                }
            }

            if (existingQuestion == null) {
                System.out.println("Error: Question not found with ID: " + questionId);
                return;
            }

            System.out.println("Current question: " + existingQuestion);
            System.out.println("Leave field blank to keep current value");

            System.out.print("New question text [" + existingQuestion.getText() + "]: ");
            String text = sc.nextLine();
            if (text.isEmpty()) {
                text = existingQuestion.getText();
            }

            System.out.print("Option 1 [" + existingQuestion.getOpt1() + "]: ");
            String o1 = sc.nextLine();
            if (o1.isEmpty()) {
                o1 = existingQuestion.getOpt1();
            }

            System.out.print("Option 2 [" + existingQuestion.getOpt2() + "]: ");
            String o2 = sc.nextLine();
            if (o2.isEmpty()) {
                o2 = existingQuestion.getOpt2();
            }

            System.out.print("Option 3 [" + existingQuestion.getOpt3() + "]: ");
            String o3 = sc.nextLine();
            if (o3.isEmpty()) {
                o3 = existingQuestion.getOpt3();
            }

            System.out.print("Option 4 [" + existingQuestion.getOpt4() + "]: ");
            String o4 = sc.nextLine();
            if (o4.isEmpty()) {
                o4 = existingQuestion.getOpt4();
            }

            System.out.print("Correct option (1-4) [" + existingQuestion.getCorrectOption() + "]: ");
            String coInput = sc.nextLine().trim();
            int co;
            if (coInput.isEmpty()) {
                co = existingQuestion.getCorrectOption();
            } else {
                co = Integer.parseInt(coInput);
            }

            System.out.print("Difficulty (EASY/MEDIUM/HARD) [" + existingQuestion.getDifficulty() + "]: ");
            String diff = sc.nextLine().trim().toUpperCase();
            if (diff.isEmpty()) {
                diff = existingQuestion.getDifficulty();
            }

            Question updatedQuestion = new Question(questionId, text, o1, o2, o3, o4, co, diff);
            boolean success = admin.updateQuestion(updatedQuestion);
            if (success) {
                System.out.println("Question updated successfully!");
            } else {
                System.out.println("Failed to update question!");
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid number for ID.");
        }
    }

    private static void deleteQuestion() throws Exception {
        System.out.println("\n--- Delete Question ---");
        System.out.print("Enter question ID to delete: ");
        try {
            int questionId = Integer.parseInt(sc.nextLine().trim());

            // Show question info before deletion
            List<Question> allQuestions = admin.listQuestions();
            Question questionToDelete = null;
            for (Question q : allQuestions) {
                if (q.getId() == questionId) {
                    questionToDelete = q;
                    break;
                }
            }

            if (questionToDelete == null) {
                System.out.println("Error: Question not found with ID: " + questionId);
                return;
            }

            System.out.println("Question to delete: " + questionToDelete);
            System.out.print("Are you sure you want to delete this question? (y/n): ");
            String confirm = sc.nextLine().trim();

            if (confirm.equalsIgnoreCase("y")) {
                boolean success = admin.deleteQuestion(questionId);
                if (success) {
                    System.out.println("Question deleted successfully!");
                } else {
                    System.out.println("Failed to delete question!");
                }
            } else {
                System.out.println("Deletion cancelled.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid number for ID.");
        }
    }

    private static void userMenu() {
        while (true) {
            System.out.println("\n--- User Menu ---");
            System.out.println("1) Play Quiz");
            System.out.println("2) Logout");
            System.out.print("Choose: ");
            String c = sc.nextLine().trim();
            try {
                if ("1".equals(c)) {
                    System.out.print("Choose difficulty (EASY/MEDIUM/HARD): ");
                    String d = sc.nextLine().trim().toUpperCase();
                    quiz.playQuiz(current.getId(), d);
                } else if ("2".equals(c)) { current = null; break; }
                else System.out.println("Invalid");
            } catch (Exception e) { e.printStackTrace(); }
        }
    }
}
