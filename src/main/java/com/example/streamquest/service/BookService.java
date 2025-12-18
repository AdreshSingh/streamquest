package com.example.streamquest.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.streamquest.models.Book;
import com.example.streamquest.repository.BookRepository;

@Service
public class BookService {
    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public Book addBook(Book book) {
        bookRepository.saveAndFlush(book);
        return book;
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }
}
