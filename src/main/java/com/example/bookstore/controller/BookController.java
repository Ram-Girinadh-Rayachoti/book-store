package com.example.bookstore.controller;

import com.example.bookstore.entity.Author;
import com.example.bookstore.entity.Book;
import com.example.bookstore.service.BookService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    // GET /api/books?id=1  or  GET /api/books?name=Clean Code
    @GetMapping("/books")
    public List<Book> getBook(@RequestParam(required = false) Long id,
                              @RequestParam(required = false) String name) {
        if (id != null) {
            return List.of(bookService.getBookById(id));
        }
        if (name != null && !name.isBlank()) {
            return bookService.getBooksByName(name);
        }
        throw new IllegalArgumentException("Either 'id' or 'name' must be provided");
    }

    // GET /api/authors/top?k=3
    @GetMapping("/authors/top")
    public List<Author> getTopAuthors(@RequestParam(defaultValue = "5") int k) {
        return bookService.getTopAuthors(k);
    }
}