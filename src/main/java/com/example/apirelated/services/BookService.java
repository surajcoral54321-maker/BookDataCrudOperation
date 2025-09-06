package com.example.apirelated.services;

import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.apirelated.dto.BookRequest;
import com.example.apirelated.dto.BookResponse;
import com.example.apirelated.entities.BookEntities;
import com.example.apirelated.repository.BookRepository;

@Service
public class BookService {
    @Autowired
    public BookRepository bookRepository;

    public List<BookResponse> getAllBooks() {
        return bookRepository.findAll().stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    public BookResponse addBook(BookRequest book) {
        BookEntities entity = new BookEntities();
        entity.setTitle(book.getTitle());
        entity.setAuthor(book.getAuthor());
        BookEntities value = bookRepository.save(entity);

        return mapToResponse(value);
    }

    public BookResponse getBookId(int id) {
        try {
            BookEntities entities = bookRepository.findById(id);
            return mapToResponse(entities);
        } catch (Exception e) {
            return null;
        }
    }

    public BookResponse updateBook(int id,BookRequest bookRequest){
        BookEntities entity=bookRepository.findById(id);
        entity.setTitle(bookRequest.getTitle());
        entity.setAuthor(bookRequest.getAuthor());
        BookEntities update=bookRepository.save(entity);
        return mapToResponse(update);
    }

    private BookResponse mapToResponse(BookEntities entity) {
        return new BookResponse(entity.getId(), entity.getTitle(), entity.getAuthor());
    }

    public String deleteBook(int id){
        return  "data deleted suceessfully";
    }
}
