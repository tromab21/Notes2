package com.example.notes2.beans;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Note {

    private String title;
    private String content;
    private LocalDate date;
    private String type;

    public static final DateTimeFormatter DTF = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    public Note(String title, String content, LocalDate date, String type) {
        this.title = title;
        this.content = content;
        this.date = date;
        this.type = type;
    }

    public Note(String value){
        String[] tokens = value.split(";");
        this.title = tokens[0];
        this.content = tokens[1];
        this.date = LocalDate.parse(tokens[2], DTF);
        this.type = tokens[3];
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getType() {
        return type;
    }
}
