package ru.krasnov.model;

public class AnswerOption {
    private int id;
    private int stageId;
    private String answerText;
    private boolean correct;
    public AnswerOption(int id, int stageId, String answerText, boolean correct) {
        this.id = id;
        this.stageId = stageId;
        this.answerText = answerText;
        this.correct = correct;
    }
    public AnswerOption() {

    }
    public int getId() {
        return id;
    }
    public int getStageId() {
        return stageId;
    }
    public String getAnswerText() {
        return answerText;
    }
    public boolean isCorrect() {
        return correct;
    }
    public void setId(int id) {
        this.id = id;
    }
    public void setStageId(int stageId) {
        this.stageId = stageId; 
    }
    public void setAnswerText(String answerText) {
        this.answerText = answerText;
    }
    public void setCorrect(boolean correct) {
        this.correct = correct;
    }
    
}
