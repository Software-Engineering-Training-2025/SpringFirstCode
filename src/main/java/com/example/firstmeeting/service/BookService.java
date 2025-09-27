package com.example.firstmeeting.service;

import com.example.firstmeeting.model.Book;
import com.example.firstmeeting.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
public class BookService {
    @Autowired
    private BookRepository bookRepository;

    public Book findBookById(long id){
        return bookRepository.findById(id).get();
    }

    public List<Book> findAllBooks(){
        return bookRepository.findAll();
    }

    public Book createBook(Book book){
        Book savedBook = bookRepository.save(book);
        return savedBook;
    }


}
