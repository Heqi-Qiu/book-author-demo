package com.example.library.controller;

import com.example.library.entity.Author;
import com.example.library.service.AuthorService;
import jakarta.validation.Valid;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/authors")
public class AuthorController {

    private final AuthorService authorService;

    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    @GetMapping
    public String listAuthors(Model model) {
        model.addAttribute("authors", authorService.findAll());
        return "authors-list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("author", new Author());
        model.addAttribute("formTitle", "Add New Author");
        return "author-form";
    }

    @PostMapping
    public String createAuthor(@Valid @ModelAttribute("author") Author author,
                               BindingResult bindingResult,
                               Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("formTitle", "Add New Author");
            return "author-form";
        }
        try {
            authorService.save(author);
            return "redirect:/authors";
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("formTitle", "Add New Author");
            model.addAttribute("errorMessage", "Integrity error (maybe duplicate email): " + e.getMostSpecificCause().getMessage());
            return "author-form";
        }
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        Author author = authorService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Author not found: " + id));
        model.addAttribute("author", author);
        model.addAttribute("formTitle", "Edit Author");
        return "author-form";
    }

    @PostMapping("/{id}")
    public String updateAuthor(@PathVariable Long id,
                               @Valid @ModelAttribute("author") Author author,
                               BindingResult bindingResult,
                               Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("formTitle", "Edit Author");
            return "author-form";
        }
        try {
            authorService.update(id, author);
            return "redirect:/authors";
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("formTitle", "Edit Author");
            model.addAttribute("errorMessage", "Integrity error (maybe duplicate email): " + e.getMostSpecificCause().getMessage());
            return "author-form";
        }
    }
}
