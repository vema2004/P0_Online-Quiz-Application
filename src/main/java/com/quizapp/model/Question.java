
package com.quizapp.model;

public class Question {
    private int id;
    private String text;
    private String opt1, opt2, opt3, opt4;
    private int correctOption;
    private String difficulty;

    public Question() {
    }

    public Question(String text, String opt1, String opt2, String opt3, String opt4, int correctOption, String difficulty) {
        this.text = text;
        this.opt1 = opt1;
        this.opt2 = opt2;
        this.opt3 = opt3;
        this.opt4 = opt4;
        this.correctOption = correctOption;
        this.difficulty = difficulty;
    }

    public Question(int id, String text, String opt1, String opt2, String opt3, String opt4, int correctOption, String difficulty) {
        this(text, opt1, opt2, opt3, opt4, correctOption, difficulty);
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getOpt1() {
        return opt1;
    }

    public void setOpt1(String opt1) {
        this.opt1 = opt1;
    }

    public String getOpt2() {
        return opt2;
    }

    public void setOpt2(String opt2) {
        this.opt2 = opt2;
    }

    public String getOpt3() {
        return opt3;
    }

    public void setOpt3(String opt3) {
        this.opt3 = opt3;
    }

    public String getOpt4() {
        return opt4;
    }

    public void setOpt4(String opt4) {
        this.opt4 = opt4;
    }

    public int getCorrectOption() {
        return correctOption;
    }

    public void setCorrectOption(int correctOption) {
        this.correctOption = correctOption;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }

    @Override
    public String toString() {
        return id + ") " + text + " [" + difficulty + "]\n1) " + opt1 + " 2) " + opt2 + " 3) " + opt3 + " 4) " + opt4 + " (Ans:" + correctOption + ")";
    }

}
