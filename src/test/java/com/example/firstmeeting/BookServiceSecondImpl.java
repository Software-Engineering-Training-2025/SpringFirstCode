package com.example.firstmeeting;

import org.springframework.stereotype.Component;

import java.util.List;
@Component
public class BookServiceSecondImpl implements BookServiceInterface{
    public BookServiceSecondImpl(){
        System.out.println("Creating bookService object");
    }
    public List<String> getBooksName() {
        return List.of("dynamic 2 programming",
                "reactive 2 programming");
    }
}
