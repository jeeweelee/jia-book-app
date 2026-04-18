package com.booksai.booksai.controller;

import com.booksai.booksai.dto.BookDto;
import com.booksai.booksai.services.GoogleBooksService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class BookController {

    private final GoogleBooksService googleBooksService;

    public BookController(GoogleBooksService googleBooksService) {
        this.googleBooksService = googleBooksService;
    }

    @GetMapping("/api/books/search")
    public List<BookDto> searchBooks(@RequestParam String q) {
        return googleBooksService.searchBooks(q);
    }
}
