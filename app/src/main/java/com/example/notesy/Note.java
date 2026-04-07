package com.example.notesy;

public class Note {
    private int id;
    private String title;
    private String description;
    private String imagePath;
    private String date;
    private String priority;

    public Note(int id, String title, String description, String imagePath, String date, String priority) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.imagePath = imagePath;
        this.date = date;
        this.priority = priority;
    }

    public Note(String title, String description, String imagePath, String date, String priority) {
        this.title = title;
        this.description = description;
        this.imagePath = imagePath;
        this.date = date;
        this.priority = priority;
    }

    // Getters
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getImagePath() { return imagePath; }
    public String getDate() { return date; }
    public String getPriority() { return priority; }
}
