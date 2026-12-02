package com.example.bookapi.controller;

import com.example.bookapi.entity.Author;
import com.example.bookapi.repository.AuthorRepository;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/authors")
public class AuthorController {
    public record NameRequest(@NotBlank @Size(max=120) String name) {}
    private final AuthorRepository authors;
    public AuthorController(AuthorRepository authors) { this.authors = authors; }
    @GetMapping public List<Author> getAll() { return authors.findAll(); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public Author create(@Valid @RequestBody NameRequest request) { return authors.save(new Author(request.name())); }
}
