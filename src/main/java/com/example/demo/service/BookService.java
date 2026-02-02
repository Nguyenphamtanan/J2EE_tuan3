package com.example.demo.service;

import com.example.demo.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookService {

    private List<Book> books = new ArrayList<>();
    private Long nextId = 4L;

    public BookService() {
        books.add(new Book(1L, "Spring Boot", "Java", 100000));
        books.add(new Book(2L, "Java Core", "James Gosling", 120000));
        books.add(new Book(3L, "REST API", "Spring Team", 90000));
    }

    public List<Book> getAllBooks() {
        return books;
    }

    public Book getBookById(Long id) {
        return books.stream()
                .filter(book -> book.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public void addBook(Book book) {
        books.add(book);
        book.setId(nextId++);
    }

    public void updateBook(Long id, Book updatedBook) {
        books.stream()
                .filter(book -> book.getId().equals(id))
                .findFirst()
                .ifPresent(book -> {
                    book.setTitle(updatedBook.getTitle());
                    book.setAuthor(updatedBook.getAuthor());
                    book.setPrice(updatedBook.getPrice());
                });
    }

    public void deleteBook(Long id) {
        books.removeIf(book -> id.equals(book.getId()));
    }

}

