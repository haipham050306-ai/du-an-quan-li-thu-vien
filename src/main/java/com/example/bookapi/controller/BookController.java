package com.example.bookapi.controller;

import com.example.bookapi.dto.BookRequest;
import com.example.bookapi.dto.BookResponse;
import com.example.bookapi.entity.Book;
import com.example.bookapi.exception.NotFoundException;
import com.example.bookapi.repository.AuthorRepository;
import com.example.bookapi.repository.BookRepository;
import com.example.bookapi.repository.CategoryRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {
    private final BookRepository books;
    private final AuthorRepository authors;
    private final CategoryRepository categories;

    public BookController(BookRepository books, AuthorRepository authors, CategoryRepository categories) {
        this.books = books; this.authors = authors; this.categories = categories;
    }

    @GetMapping
    public List<BookResponse> getAll() { return books.findAll().stream().map(BookResponse::from).toList(); }

    @GetMapping("/{id}")
    public BookResponse getById(@PathVariable Long id) { return BookResponse.from(findBook(id)); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BookResponse create(@Valid @RequestBody BookRequest request) {
        return BookResponse.from(books.save(toBook(new Book(), request)));
    }

    @PutMapping("/{id}")
    public BookResponse update(@PathVariable Long id, @Valid @RequestBody BookRequest request) {
        return BookResponse.from(books.save(toBook(findBook(id), request)));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { books.delete(findBook(id)); }

    private Book findBook(Long id) {
        return books.findById(id).orElseThrow(() -> new NotFoundException("Không tìm thấy sách id=" + id));
    }

    private Book toBook(Book book, BookRequest request) {
        book.setTitle(request.title()); book.setPrice(request.price());
        book.setAuthor(authors.findById(request.authorId())
                .orElseThrow(() -> new NotFoundException("Không tìm thấy tác giả id=" + request.authorId())));
        book.setCategory(categories.findById(request.categoryId())
                .orElseThrow(() -> new NotFoundException("Không tìm thấy thể loại id=" + request.categoryId())));
        return book;
    }
}
