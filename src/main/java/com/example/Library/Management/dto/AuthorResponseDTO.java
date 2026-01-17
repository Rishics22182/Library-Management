package com.example.Library.Management.dto;

import java.util.List;

public class AuthorResponseDTO {

    private int authInt;
    private String authname;
    private String email;

    private List<BookResponseDTO> books;

    public int getAuthInt() {
        return authInt;
    }

    public void setAuthInt(int authInt) {
        this.authInt = authInt;
    }

    public String getAuthname() {
        return authname;
    }

    public void setAuthname(String authname) {
        this.authname = authname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public  List<BookResponseDTO> getBooks() {
        return books;
    }

    public void setBooks(List<BookResponseDTO> books) {
        this.books = books;
    }
}
