package com.example.demo.model;


public class Book {


    private Long id;
    private String title;
    private String author;
    private double price;


    // Constructor rỗng (bắt buộc cho Spring / JSON)
    public Book() {
    }


    // Constructor đầy đủ
    public Book(Long id, String title, String author, double price) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.price = price;
    }


    // Getter & Setter
    public Long getId() {
        return id;
    }


    public void setId(Long id) {
        this.id = id;
    }


    public String getTitle() {
        return title;
    }


    public void setTitle(String title) {
        this.title = title;
    }


    public String getAuthor() {
        return author;
    }


    public void setAuthor(String author) {
        this.author = author;
    }


    public double getPrice() {
        return price;
    }


    public void setPrice(double price) {
        this.price = price;
    }
}