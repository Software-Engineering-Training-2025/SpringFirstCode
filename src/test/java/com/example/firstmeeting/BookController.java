package com.example.firstmeeting;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class BookController {
    @Autowired
    @Qualifier("whatever")
    private BookServiceInterface bookServiceInterface;

    public BookController(){
        System.out.println("Creating book Controller");
    }

    @GetMapping("book/names")
    public List<String> getBooksName() {
        return bookServiceInterface.getBooksName();
    }
}
