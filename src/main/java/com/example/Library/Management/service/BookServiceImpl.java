package com.example.Library.Management.service;
import com.example.Library.Management.dto.BookRequestDTO;
import com.example.Library.Management.dto.BookResponseDTO;
import com.example.Library.Management.exception.AuthorNotFoundException;
import com.example.Library.Management.exception.BookNotFoundException;
import com.example.Library.Management.model.Author;
import com.example.Library.Management.model.Book;
import com.example.Library.Management.repository.AuthorRepo;
import com.example.Library.Management.repository.BookRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookServiceImpl implements BookService{
    @Autowired
    private BookRepo bookRepo;

    @Autowired
    private AuthorRepo authorRepo;

    @Override
    public String addBook(BookRequestDTO dto) {
        Author author = authorRepo.findById(dto.getAuthorId())
                .orElseThrow(() -> new AuthorNotFoundException("Author not found with id: " + dto.getAuthorId()));

        Book book = new Book();
        book.setName(dto.getName());
        book.setPages(dto.getPages());
        book.setGenre(dto.getGenre());
        book.setRentPrice(dto.getPrice());
        book.setAuthor(author);

        bookRepo.save(book);
        return "Book saved successfully.";
    }

    @Override
    public BookResponseDTO findBook(int bookId) {
        Book book = bookRepo.findById(bookId)
                .orElseThrow(() -> new BookNotFoundException("Book not found with id: " + bookId));

        return toBookResponseDTO(book);
    }

    @Override
    public List<BookResponseDTO> findAll() {
        List<Book> books = bookRepo.findAll();
        List<BookResponseDTO> dtoList = new ArrayList<>();

        for (Book book : books) {
            dtoList.add(toBookResponseDTO(book));
        }

        return dtoList;
    }

    @Override
    public String deleteBook(int bookId) {
        if (!bookRepo.existsById(bookId)) {
            throw new BookNotFoundException("Book not found with id: " + bookId);
        }
        bookRepo.deleteById(bookId);
        return "Book deleted successfully.";
    }

    private BookResponseDTO toBookResponseDTO(Book book) {
        if (book == null) {
            return null;
        }

        BookResponseDTO dto = new BookResponseDTO();
        dto.setBookId(book.getBookId());
        dto.setName(book.getName());
        dto.setPages(book.getPages());
        dto.setGenre(book.getGenre());
        dto.setPrice(book.getRentPrice());

        Author author = book.getAuthor();
        if (author != null) {
            dto.setAuthorId(author.getAuthId());
            dto.setAuthorName(author.getAuthname());
        }

        return dto;
    }
}
