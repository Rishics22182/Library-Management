package com.example.Library.Management.service;

import com.example.Library.Management.dto.AuthorRequestDTO;
import com.example.Library.Management.dto.AuthorResponseDTO;
import com.example.Library.Management.dto.BookResponseDTO;
import com.example.Library.Management.exception.AuthorNotFoundException;
import com.example.Library.Management.model.Author;
import com.example.Library.Management.model.Book;
import com.example.Library.Management.repository.AuthorRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AuthorServiceImpl implements AuthorService{
    @Autowired
    private AuthorRepo authorRepo;

    @Override
    public String addAuthor(AuthorRequestDTO dto) {
        Author author = new Author();
        author.setAuthname(dto.getAuthname());
        author.setEmail(dto.getEmail());

        authorRepo.save(author);
        return "Author saved successfully.";
    }

    @Override
    public AuthorResponseDTO findAuthor(int authorId) {
        Author author = authorRepo.findById(authorId)
                .orElseThrow(() -> new AuthorNotFoundException("Author not found with id: " + authorId));

        return toAuthorResponseDTO(author);
    }

    @Override
    public List<AuthorResponseDTO> findAll() {
        List<Author> authors = authorRepo.findAll();
        List<AuthorResponseDTO> dtoList = new ArrayList<>();

        for (Author author : authors) {
            dtoList.add(toAuthorResponseDTO(author));
        }

        return dtoList;
    }

    @Override
    public String deleteAuthor(int authorId) {
        if (!authorRepo.existsById(authorId)) {
            throw new AuthorNotFoundException("Author not found with id: " + authorId);
        }
        authorRepo.deleteById(authorId);
        return "Author deleted successfully.";
    }

    private AuthorResponseDTO toAuthorResponseDTO(Author author) {
        if (author == null) return null;

        AuthorResponseDTO dto = new AuthorResponseDTO();
        dto.setAuthInt(author.getAuthId());
        dto.setAuthname(author.getAuthname());
        dto.setEmail(author.getEmail());

        List<BookResponseDTO> bookDtos = new ArrayList<>();
        if (author.getBooks() != null) {
            for (Book book : author.getBooks()) {
                BookResponseDTO br = new BookResponseDTO();
                br.setBookId(book.getBookId());
                br.setName(book.getName());
                br.setPages(book.getPages());
                br.setGenre(book.getGenre());
                br.setPrice(book.getRentPrice());
                br.setAuthorId(author.getAuthId());
                br.setAuthorName(author.getAuthname());
                bookDtos.add(br);
            }
        }
        dto.setBooks(bookDtos);
        return dto;
    }
}
