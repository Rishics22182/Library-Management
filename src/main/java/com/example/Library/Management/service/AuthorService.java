package com.example.Library.Management.service;
import com.example.Library.Management.dto.AuthorRequestDTO;
import com.example.Library.Management.dto.AuthorResponseDTO;

import java.util.List;

public interface AuthorService {
    String addAuthor(AuthorRequestDTO dto);
    AuthorResponseDTO findAuthor(int authorId);
    List<AuthorResponseDTO> findAll();
    String deleteAuthor(int authorId);
}
