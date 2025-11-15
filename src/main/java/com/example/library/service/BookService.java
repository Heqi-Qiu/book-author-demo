package com.example.library.service;

import com.example.library.entity.Book;
import com.example.library.repository.BookRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> findAll() {
        return bookRepository.findAll();
    }

    public Optional<Book> findById(Long id) {
        return bookRepository.findById(id);
    }

    public Book save(Book book) throws DataIntegrityViolationException {
        return bookRepository.save(book);
    }

    public Book update(Long id, Book updatedBook) {
        return bookRepository.findById(id)
                .map(existing -> {
                    existing.setTitle(updatedBook.getTitle());
                    existing.setIsbn(updatedBook.getIsbn());
                    existing.setPrice(updatedBook.getPrice());
                    existing.setPublishedDate(updatedBook.getPublishedDate());
                    existing.setAuthor(updatedBook.getAuthor());
                    return bookRepository.save(existing);
                })
                .orElseThrow(() -> new IllegalArgumentException("Book not found: " + id));
    }

    public List<Book> findBooksByAuthorName(String name) {
        return bookRepository.findBooksByAuthorName(name);
    }

    public List<BookRepository.BookAuthorView> findAllBookAuthorPairs() {
        return bookRepository.findAllBookAuthorPairs();
    }
}
