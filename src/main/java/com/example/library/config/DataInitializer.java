package com.example.library.config;

import com.example.library.entity.Author;
import com.example.library.entity.Book;
import com.example.library.repository.AuthorRepository;
import com.example.library.repository.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;

@Component
public class DataInitializer implements CommandLineRunner {

    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;

    public DataInitializer(AuthorRepository authorRepository,
                           BookRepository bookRepository) {
        this.authorRepository = authorRepository;
        this.bookRepository = bookRepository;
    }

    @Override
    public void run(String... args) {
        if (authorRepository.count() > 0 || bookRepository.count() > 0) {
            return;
        }

        Author a1 = new Author("Alice Walker", "alice@example.com", "Award-winning novelist.");
        Author a2 = new Author("Bob Smith", "bob@example.com", "Tech writer and educator.");
        Author a3 = new Author("Carol Johnson", "carol@example.com", "Science fiction author.");
        Author a4 = new Author("David Kim", "david@example.com", "Fantasy writer.");
        Author a5 = new Author("Emma Chen", "emma@example.com", "Non-fiction author.");

        Author a6 = new Author("Frank Li", "frank@example.com", "Historian.");
        Author a7 = new Author("Grace Park", "grace@example.com", "Literary fiction.");
        Author a8 = new Author("Henry Miller", "henry@example.com", "Classic author.");
        Author a9 = new Author("Ivy Lee", "ivy@example.com", "Children's books.");
        Author a10 = new Author("Jack Brown", "jack@example.com", "Mystery writer.");

        authorRepository.save(a1);
        authorRepository.save(a2);
        authorRepository.save(a3);
        authorRepository.save(a4);
        authorRepository.save(a5);
        authorRepository.save(a6);
        authorRepository.save(a7);
        authorRepository.save(a8);
        authorRepository.save(a9);
        authorRepository.save(a10);

        bookRepository.save(new Book("The Color Purple 2", "ISBN-0001", LocalDate.of(2020, 1, 10), new BigDecimal("19.99"), a1));
        bookRepository.save(new Book("Spring Boot in Action", "ISBN-0002", LocalDate.of(2021, 3, 15), new BigDecimal("29.99"), a2));
        bookRepository.save(new Book("Java for Beginners", "ISBN-0003", LocalDate.of(2019, 5, 20), new BigDecimal("24.99"), a2));
        bookRepository.save(new Book("Space Odyssey", "ISBN-0004", LocalDate.of(2018, 7, 7), new BigDecimal("17.99"), a3));
        bookRepository.save(new Book("Dragons of Fire", "ISBN-0005", LocalDate.of(2022, 2, 2), new BigDecimal("21.50"), a4));

        bookRepository.save(new Book("Mindful Living", "ISBN-0006", LocalDate.of(2020, 9, 1), new BigDecimal("15.99"), a5));
        bookRepository.save(new Book("World History 101", "ISBN-0007", LocalDate.of(2017, 11, 30), new BigDecimal("34.99"), a6));
        bookRepository.save(new Book("Ocean Tales", "ISBN-0008", LocalDate.of(2021, 6, 18), new BigDecimal("12.99"), a9));
        bookRepository.save(new Book("Mystery Mansion", "ISBN-0009", LocalDate.of(2019, 10, 31), new BigDecimal("16.99"), a10));
        bookRepository.save(new Book("Poems of Grace", "ISBN-0010", LocalDate.of(2016, 4, 12), new BigDecimal("9.99"), a7));
    }
}
