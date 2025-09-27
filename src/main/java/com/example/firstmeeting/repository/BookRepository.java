package com.example.firstmeeting.repository;

import com.example.firstmeeting.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {
}
