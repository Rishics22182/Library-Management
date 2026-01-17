package com.example.Library.Management.model;

import com.example.Library.Management.enums.Genre;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="books")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int bookId;
    private String name;
    private int pages;

    @Enumerated(EnumType.STRING)
    private Genre genre;   // NEW FIELD

    @ManyToOne
    @JoinColumn
    private Author author;

    private double price;

    @OneToMany(mappedBy = "book")
    private List<Transaction> transactions = new ArrayList<>();

    public Book() {
    }

    public Book(int bookId, String name, int pages, Genre genre, Author author, double price, List<Transaction> transactions) {
        this.bookId = bookId;
        this.name = name;
        this.pages = pages;
        this.genre = genre;
        this.author = author;
        this.price = price;
        this.transactions = transactions;
    }

    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPages() {
        return pages;
    }

    public void setPages(int pages) {
        this.pages = pages;
    }

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public void setTransactions(List<Transaction> transactions) {
        this.transactions = transactions;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
