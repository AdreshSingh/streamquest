package com.example.streamquest.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.streamquest.models.Book;

public interface BookRepository extends JpaRepository<Book, Long> {
    
}
