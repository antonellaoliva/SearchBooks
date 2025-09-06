package com.example.searchbooks.modelo;

import java.io.Serializable;

public class Book implements Serializable {
    private String title;
    private String author;
    private int year;
    private String description;

    private int image;

    public Book(String title, String author, int year, String description, int image) {
        this.title = title;
        this.author = author;
        this.year = year;
        this.description = description;
        this.image = image;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getYear() {
        return year;
    }

    public String getDescription() {
        return description;
    }

    public int getImage(){
        return image;
    }
}
