package com.example.demo.controller;

import com.example.demo.entity.Book;
import com.example.demo.service.BookService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController("/api/book")
@AllArgsConstructor
public class BookController {

    private final BookService service;

    @GetMapping
    public List<Book> getAll(){
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Book getById(@PathVariable("id") Integer id){
        return service.getById(id);
    }

    // i know its bad to not using DTO and directly to Entity object for request json, because you just asking for prototype, right?
    @PostMapping
    public Book create(@RequestBody Book body){
        return service.create(body);
    }

    @PostMapping("/{id}")
    public Book update(@PathVariable("id") Integer id,@RequestBody Book body){
        return service.update(id,body);
    }

    // should accept some data for cancel detail
    @PostMapping("/{id}")
    public Book cancel(@PathVariable("id") Integer id){
        return service.cancel(id);
    }
}
