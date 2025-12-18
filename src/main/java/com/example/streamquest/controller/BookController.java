package com.example.streamquest.controller;
// package com.example.studentmanagement.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.streamquest.models.Book;
import com.example.streamquest.service.BookService;

// import com.example.studentmanagement.model.Book;
// import com.example.studentmanagement.service.BookService;

@RestController
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    public Book addBook(@RequestBody Book book) {
        return bookService.addBook(book);
    }

    @GetMapping
    public List<Book> getBooks() {
        return bookService.getAllBooks();
    }
}
