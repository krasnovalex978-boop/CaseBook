package ru.krasnov.model;

public class InvestigationPerson {
    private int id;
    private int investigationId;
    private String name;
    private int age;
    private String biography;
    private String photoPath;
    private String role;
    private boolean culprit;

    public InvestigationPerson(int id, int investigationId, String name, int age, String biography, String photoPath, String role, boolean culprit) {
        this.id = id;
        this.investigationId = investigationId;
        this.name = name;
        this.age = age;
        this.biography = biography;
        this.photoPath = photoPath;
        this.role = role;
        this.culprit = culprit;
    }
    public InvestigationPerson() {
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public int getInvestigationId() {
        return investigationId;
    }
    public void setInvestigationId(int investigationId) {
        this.investigationId = investigationId;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public String getBiography() {
        return biography;
    }
    public void setBiography(String biography) {
        this.biography = biography;
    }
    public String getPhotoPath() {
        return photoPath;
    }
    public void setPhotoPath(String photoPath) {
        this.photoPath = photoPath;
    }
    public String getRole() {
        return role;
    }
    public void setRole(String role) {
        this.role = role;
    }
    public boolean isCulprit() {
        return culprit;
    }
    public void setCulprit(boolean culprit) {
        this.culprit = culprit;
    }
    
}
