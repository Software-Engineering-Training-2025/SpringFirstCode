package com.example.firstmeeting;

import org.springframework.stereotype.Component;

import java.util.List;

@Component("whatever")
public class BookService implements BookServiceInterface{
    public BookService(){
        System.out.println("Creating bookService object");
    }
    public List<String> getBooksName() {
        return List.of("dynamic programming",
                "reactive programming");
    }
}
