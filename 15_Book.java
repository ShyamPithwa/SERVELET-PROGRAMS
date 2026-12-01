package com.demo;


// Section 11.5 - Book model for the Online Book Store mini-project
public class Book {
    private final int id;
    private final String title, author;
    private final double price;

    public Book(int id, String title, String author, double price) {
        this.id = id; this.title = title; this.author = author; this.price = price;
    }
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public double getPrice() { return price; }
}
