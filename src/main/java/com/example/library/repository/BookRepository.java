package com.example.library.repository;

import com.example.library.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {

    @Query("SELECT b FROM Book b JOIN b.author a WHERE LOWER(a.name) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<Book> findBooksByAuthorName(@Param("name") String name);

    interface BookAuthorView {
        String getTitle();
        String getAuthorName();
    }

    @Query("SELECT b.title AS title, a.name AS authorName " +
           "FROM Book b JOIN b.author a")
    List<BookAuthorView> findAllBookAuthorPairs();
}
