package com.example.libraryapp;

public class Book {
    private String title;
    private String author;
    private String description;
    private String imageUrl;
    private String isbn;

    public Book(String title, String author, String description, String imageUrl, String isbn) {
        this.title = title;
        this.author = author;
        this.description = description;
        this.imageUrl = imageUrl;
        this.isbn = isbn;
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getDescription() { return description; }
    public String getImageUrl() { return imageUrl; }
    public String getIsbn() { return isbn; }
}