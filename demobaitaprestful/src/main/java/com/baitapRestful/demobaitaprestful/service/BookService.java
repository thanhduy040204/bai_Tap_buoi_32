package com.baitapRestful.demobaitaprestful.service;

import com.baitapRestful.demobaitaprestful.entity.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookService {
    private final List<Book> books = new ArrayList<>();

    public BookService() {
        books.add(new Book(1, "Java Basics", "John Smith"));
        books.add(new Book(2, "Spring Boot Guide", "John Smith"));
        books.add(new Book(3, "Learning Python", "Alice"));
        books.add(new Book(4, "Data Structures", "Bob"));
    }

    public List<Book> findByAuthor(String author) {
        return books.stream()
                .filter(b -> b.getAuthor().equalsIgnoreCase(author.trim()))
                .collect(Collectors.toList());
    }
}

