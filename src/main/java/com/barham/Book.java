package com.barham;

public class Book {

    private static int nextId = 0;
    private int id;
    private String title;
    private String author;
    private String isbn;
    private boolean isAvailable;

    public Book(int nextId, String title, String author, String isbn) {
        this.id = nextId++;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.isAvailable = true;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getISBN() {
        return isbn;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setISBN(String isbn) {
        this.isbn = isbn;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void borrowBook() {
        if (isAvailable) {
            isAvailable = false;
            System.out.println("Book borrowed successfully.");
        } else {
            System.out.println("This book is already borrowed.");
        }
    }

    public void returnBook() {
        if (!isAvailable) {
            isAvailable = true;
            System.out.println("Book returned successfully.");
        } else {
            System.out.println("This book is already available.");
        }
    }

    public void updateBookDetails(String title , String author , String isbn){
      this.title = title;
      this.author = author;
      this.isbn = isbn;
    }

}