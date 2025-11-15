package com.example.library.controller;

import com.example.library.entity.Author;
import com.example.library.entity.Book;
import com.example.library.service.AuthorService;
import com.example.library.service.BookService;
import jakarta.validation.Valid;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;
    private final AuthorService authorService;

    public BookController(BookService bookService,
                          AuthorService authorService) {
        this.bookService = bookService;
        this.authorService = authorService;
    }

    @GetMapping
    public String listBooks(@RequestParam(value = "authorName", required = false) String authorName,
                            Model model) {
        List<Book> books;
        if (authorName != null && !authorName.isBlank()) {
            books = bookService.findBooksByAuthorName(authorName);
            model.addAttribute("authorName", authorName);
        } else {
            books = bookService.findAll();
        }
        model.addAttribute("books", books);
        model.addAttribute("bookAuthorPairs", bookService.findAllBookAuthorPairs());
        return "books-list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("book", new Book());
        model.addAttribute("authors", authorService.findAll());
        model.addAttribute("formTitle", "Add New Book");
        return "book-form";
    }

    @PostMapping
    public String createBook(@Valid @ModelAttribute("book") Book book,
                             BindingResult bindingResult,
                             @RequestParam("authorId") Long authorId,
                             @RequestParam("publishedDateStr") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate publishedDate,
                             Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("authors", authorService.findAll());
            model.addAttribute("formTitle", "Add New Book");
            return "book-form";
        }
        Author author = authorService.findById(authorId)
                .orElseThrow(() -> new IllegalArgumentException("Author not found: " + authorId));
        book.setAuthor(author);
        book.setPublishedDate(publishedDate);

        try {
            bookService.save(book);
            return "redirect:/books";
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("authors", authorService.findAll());
            model.addAttribute("formTitle", "Add New Book");
            model.addAttribute("errorMessage", "Integrity error (maybe duplicate ISBN): " + e.getMostSpecificCause().getMessage());
            return "book-form";
        }
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        Book book = bookService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Book not found: " + id));
        model.addAttribute("book", book);
        model.addAttribute("authors", authorService.findAll());
        model.addAttribute("formTitle", "Edit Book");
        return "book-form";
    }

    @PostMapping("/{id}")
    public String updateBook(@PathVariable Long id,
                             @Valid @ModelAttribute("book") Book book,
                             BindingResult bindingResult,
                             @RequestParam("authorId") Long authorId,
                             @RequestParam("publishedDateStr") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate publishedDate,
                             Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("authors", authorService.findAll());
            model.addAttribute("formTitle", "Edit Book");
            return "book-form";
        }
        Author author = authorService.findById(authorId)
                .orElseThrow(() -> new IllegalArgumentException("Author not found: " + authorId));
        book.setAuthor(author);
        book.setPublishedDate(publishedDate);

        try {
            bookService.update(id, book);
            return "redirect:/books";
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("authors", authorService.findAll());
            model.addAttribute("formTitle", "Edit Book");
            model.addAttribute("errorMessage", "Integrity error (maybe duplicate ISBN): " + e.getMostSpecificCause().getMessage());
            return "book-form";
        }
    }
}
