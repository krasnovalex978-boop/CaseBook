package ru.krasnov.model;



import javax.validation.constraints.NotBlank;


public class Evidence {
    private int investigationId;
    private int id;
    @NotBlank 
    private String title;
    @NotBlank 
    
    private String description;
    @NotBlank 
    private String foundLocation;
    private boolean examined;

    public Evidence(int id, String title, String description, String foundLocation, boolean examined) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.foundLocation = foundLocation;
        this.examined = examined;
    }
    public Evidence() {
    }
    public int getId() {
        return id;
    }   
    public void setId(int id) {
        this.id = id;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public String getFoundLocation() {
        return foundLocation;
    }
    public void setFoundLocation(String foundLocation) {
        this.foundLocation = foundLocation;
    }
    public boolean isExamined() {
        return examined;
    }
    public void setExamined(boolean examined) {
        this.examined = examined;
    }
    public int getInvestigationId() {
        return investigationId;
    }
    public void setInvestigationId(int investigationId) {
        this.investigationId = investigationId;
    }

    
}
