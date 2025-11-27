package com.example.geoquiz;

public class Question {

    private int id;
    private String question;
    private String opt1;
    private String opt2;
    private String opt3;
    private int answerIndex;

    public Question() {}

    public Question(String question, String opt1, String opt2, String opt3, int answerIndex) {
        this.question = question;
        this.opt1 = opt1;
        this.opt2 = opt2;
        this.opt3 = opt3;
        this.answerIndex = answerIndex;
    }

    public int getId() { return id; }

    public void setId(int id) { this.id = id; }

    public String getQuestion() { return question; }

    public void setQuestion(String question) { this.question = question; }

    public String getOpt1() { return opt1; }

    public void setOpt1(String opt1) { this.opt1 = opt1; }

    public String getOpt2() { return opt2; }

    public void setOpt2(String opt2) { this.opt2 = opt2; }

    public String getOpt3() { return opt3; }

    public void setOpt3(String opt3) { this.opt3 = opt3; }

    public int getAnswerIndex() { return answerIndex; }

    public void setAnswerIndex(int answerIndex) { this.answerIndex = answerIndex; }
}
