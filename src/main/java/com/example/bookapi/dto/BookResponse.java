package com.example.bookapi.dto;

import com.example.bookapi.entity.Book;
import java.math.BigDecimal;

public record BookResponse(Long id, String title, BigDecimal price,
                           Long authorId, String authorName,
                           Long categoryId, String categoryName) {
    public static BookResponse from(Book book) {
        return new BookResponse(book.getId(), book.getTitle(), book.getPrice(),
                book.getAuthor().getId(), book.getAuthor().getName(),
                book.getCategory().getId(), book.getCategory().getName());
    }
}
