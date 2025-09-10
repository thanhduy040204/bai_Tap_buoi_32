package com.baitapRestful.demobaitaprestful.controller;

import com.baitapRestful.demobaitaprestful.entity.Book;
import com.baitapRestful.demobaitaprestful.service.BookService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class BookController {
    private final BookService bookService;

    // Constructor injection
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping("/books/search")
    public List<Book> searchBooks(@RequestParam String author) {
        return bookService.findByAuthor(author);
    }
}
