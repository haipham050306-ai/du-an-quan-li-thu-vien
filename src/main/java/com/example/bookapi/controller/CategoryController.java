package com.example.bookapi.controller;

import com.example.bookapi.entity.Category;
import com.example.bookapi.repository.CategoryRepository;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {
    public record NameRequest(@NotBlank @Size(max=80) String name) {}
    private final CategoryRepository categories;
    public CategoryController(CategoryRepository categories) { this.categories = categories; }
    @GetMapping public List<Category> getAll() { return categories.findAll(); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public Category create(@Valid @RequestBody NameRequest request) { return categories.save(new Category(request.name())); }
}
