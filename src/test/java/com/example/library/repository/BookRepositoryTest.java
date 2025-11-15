package com.example.library.repository;

import com.example.library.entity.Author;
import com.example.library.entity.Book;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private AuthorRepository authorRepository;

    @Test
    void findBooksByAuthorName_returnsBooksForAuthor() {
        Author a = new Author("Test Author", "testauthor@example.com", "bio");
        authorRepository.save(a);

        Book b1 = new Book("Test Book 1", "T-ISBN-01", LocalDate.now(), new BigDecimal("10.00"), a);
        Book b2 = new Book("Test Book 2", "T-ISBN-02", LocalDate.now(), new BigDecimal("20.00"), a);
        bookRepository.save(b1);
        bookRepository.save(b2);

        List<Book> result = bookRepository.findBooksByAuthorName("Test Author");

        assertThat(result).hasSize(2);
        assertThat(result).extracting(Book::getTitle).contains("Test Book 1", "Test Book 2");
    }
}
