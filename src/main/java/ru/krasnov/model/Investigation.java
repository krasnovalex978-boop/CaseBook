package ru.krasnov.model;

public class Investigation {
    private int id;
    private String title;
    private String description;
    private String coverImage;
    private String status;
    private String branch;


    public Investigation(int id, String title, String description, String coverImage, String status) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.coverImage = coverImage;
        this.status = status;
        this.branch = "BASE";
    }
    public Investigation() {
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
    public String getCoverImage() {
        return coverImage;
    }
    public void setCoverImage(String coverImage) {
        this.coverImage = coverImage;
    }

    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public String getBranch() {
        return branch;
    }
    public void setBranch(String branch) {
        this.branch = branch;
    }

}
