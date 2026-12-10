package ru.krasnov.model;

public class InvestigationStage {
    private int id;
    private int investigationId;
    private int stageNumber;
    private String title;
    private String storyText;
    private String question;
    private boolean completed;
    private  int attempts;
    public InvestigationStage(int id, int investigationId, int stageNumber, String title, String storyText, String question,boolean completed,int attempts) {
        this.id = id;
        this.investigationId = investigationId;
        this.stageNumber = stageNumber;
        this.title = title;
        this.storyText = storyText;
        this.question = question;
        this.completed=completed;
        this.attempts=attempts;
    }
    public InvestigationStage() {
    }
    
    public int getId() {
        return id;
    }
    public int getInvestigationId() {
        return investigationId;
    }

    public int getStageNumber() {
        return stageNumber;
    }
    public String getTitle() {
        return title;   
    }
    public String getStoryText() {
        return storyText;
    }
    public String getQuestion() {
        return question;
    }
    public void setId(int id) {
        this.id = id;
    }
    public void setInvestigationId(int investigationId) {
        this.investigationId = investigationId;
    }
    public void setStageNumber(int stageNumber) {
        this.stageNumber = stageNumber;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public void setStoryText(String storyText) {
        this.storyText = storyText;
    }
    public void setQuestion(String question) {
        this.question = question;
    }
    public boolean isCompleted() {
        return completed;
    }
    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
    public int getAttempts() {
        return attempts;
    }
    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }
    

}
