package com.example.Library.Management.controller;
import com.example.Library.Management.dto.AuthorRequestDTO;
import com.example.Library.Management.dto.AuthorResponseDTO;
import com.example.Library.Management.service.AuthorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/authors")
public class AuthorController {

    private final AuthorService authorService;

    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    @PostMapping("/add")
    public ResponseEntity<String> addAuthor(@RequestBody AuthorRequestDTO request) {
        String msg = authorService.addAuthor(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(msg);
    }

    @GetMapping("/{authorId}")
    public ResponseEntity<AuthorResponseDTO> getAuthor(@PathVariable int authorId) {
        AuthorResponseDTO dto = authorService.findAuthor(authorId);
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/getall")
    public ResponseEntity<List<AuthorResponseDTO>> getAllAuthors() {
        return ResponseEntity.ok(authorService.findAll());
    }

    @DeleteMapping("/{authorId}")
    public ResponseEntity<String> deleteAuthor(@PathVariable int authorId) {
        String msg = authorService.deleteAuthor(authorId);
        return ResponseEntity.ok(msg);
    }
}