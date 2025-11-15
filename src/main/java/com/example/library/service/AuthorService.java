package com.example.library.service;

import com.example.library.entity.Author;
import com.example.library.repository.AuthorRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AuthorService {

    private final AuthorRepository authorRepository;

    public AuthorService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    public List<Author> findAll() {
        return authorRepository.findAll();
    }

    public Optional<Author> findById(Long id) {
        return authorRepository.findById(id);
    }

    public Author save(Author author) throws DataIntegrityViolationException {
        return authorRepository.save(author);
    }

    public Author update(Long id, Author updatedAuthor) {
        return authorRepository.findById(id)
                .map(existing -> {
                    existing.setName(updatedAuthor.getName());
                    existing.setEmail(updatedAuthor.getEmail());
                    existing.setBiography(updatedAuthor.getBiography());
                    return authorRepository.save(existing);
                })
                .orElseThrow(() -> new IllegalArgumentException("Author not found: " + id));
    }
}
