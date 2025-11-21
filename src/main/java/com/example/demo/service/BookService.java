package com.example.demo.service;

import com.example.demo.entity.Book;
import com.example.demo.repository.BookRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
@AllArgsConstructor
public class BookService {

    private final BookRepository repository;

    public List<Book> getAll(){
        return repository.findAll();
    }

    public Book getById(Integer id){
        return repository.findById(id).orElseThrow(() -> new RuntimeException("not found"));
    }

    public Book create(@RequestBody Book body){
        // must validate normally like checking the seat still available or else
        // map the validated value and save it
        body.setStatus("Success");
        return repository.save(body);
    }

    public Book update(Integer id,@RequestBody Book body){
        Book book = repository.findById(id).orElseThrow(() -> new RuntimeException("not found"));
        // mapping data which necessary
        book.setFlightId(book.getFlightId());
        // ... set entire
        book.setStatus("Cancel");
        return repository.save(book);
    }

    // should accept some data for cancel detail, but its just for simplicity
    public Book cancel(Integer id){
        Book book = repository.findById(id).orElseThrow(() -> new RuntimeException("not found"));
        // set status to cancel
        book.setStatus("Cancel");
        return repository.save(book);
    }
}
