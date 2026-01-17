package com.example.Library.Management.service;

import com.example.Library.Management.dto.BookRequestDTO;
import com.example.Library.Management.dto.BookResponseDTO;

import java.util.List;

public interface BookService {
    String addBook(BookRequestDTO dto);
    BookResponseDTO findBook(int bookId);
    List<BookResponseDTO> findAll();
    String deleteBook(int bookId);
}
