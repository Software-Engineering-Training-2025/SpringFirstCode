package com.example.firstmeeting.controller;

import com.example.firstmeeting.model.Book;
import com.example.firstmeeting.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class BookController {
    @Autowired
    private BookService bookService;

    @PostMapping("/book/create")
    public Book createBook(@RequestBody Book book) {
        return bookService.createBook(book);
    }

    @GetMapping("/books")
    public List<Book> getBooks(){
        return bookService.findAllBooks();
    }

    @GetMapping("/book/{id}")
    public Book getBook(@PathVariable("id") long id){
        return bookService.findBookById(id);
    }
}
