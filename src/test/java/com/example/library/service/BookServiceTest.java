package com.example.library.service;

import com.example.library.entity.Book;
import com.example.library.repository.BookRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookService bookService;

    @Test
    void findBooksByAuthorName_delegatesToRepository() {
        String name = "Some Author";
        Book dummy = new Book();
        when(bookRepository.findBooksByAuthorName(name)).thenReturn(Collections.singletonList(dummy));

        List<Book> result = bookService.findBooksByAuthorName(name);

        assertThat(result).hasSize(1);
        verify(bookRepository, times(1)).findBooksByAuthorName(name);
    }
}
