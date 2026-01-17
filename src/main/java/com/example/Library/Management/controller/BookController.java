package com.example.Library.Management.controller;


import com.example.Library.Management.dto.BookRequestDTO;
import com.example.Library.Management.dto.BookResponseDTO;
import com.example.Library.Management.service.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("books")
public class BookController {
    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping("/add")
    public ResponseEntity<String> addBook(@RequestBody BookRequestDTO request) {
        String msg = bookService.addBook(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(msg);
    }

    @GetMapping("/{bookId}")
    public ResponseEntity<BookResponseDTO> getBook(@PathVariable int bookId) {
        BookResponseDTO dto = bookService.findBook(bookId);
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/getall")
    public ResponseEntity<List<BookResponseDTO>> getAllBooks() {
        return ResponseEntity.ok(bookService.findAll());
    }

    @DeleteMapping("/{bookId}")
    public ResponseEntity<String> deleteBook(@PathVariable int bookId) {
        String msg = bookService.deleteBook(bookId);
        return ResponseEntity.ok(msg);
    }
}
