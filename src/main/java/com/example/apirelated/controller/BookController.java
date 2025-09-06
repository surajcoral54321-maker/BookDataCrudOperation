package com.example.apirelated.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.apirelated.aoire.ApiResponse;
import com.example.apirelated.dto.BookRequest;
import com.example.apirelated.dto.BookResponse;
import com.example.apirelated.entities.BookEntities;
import com.example.apirelated.services.BookService;


@RestController
@RequestMapping("/api/v1")
public class BookController {

    @Autowired
    public BookService bookService;
    
    @GetMapping("/alldata")
    public ApiResponse<List<BookResponse>> getAllBooks(){
        return ApiResponse.success("api called successfully", bookService.getAllBooks());
    }

    @GetMapping("/{id}")
    public ApiResponse<BookResponse> getBookId(@PathVariable int id){
        return ApiResponse.success("data fetch successfully",bookService.getBookId(id));
    }

    @PostMapping("/addbook")
    public ApiResponse<BookResponse> addBook( @RequestBody BookRequest book){
        return ApiResponse.success("Data create successfully", bookService.addBook(book));
    }

    @PutMapping("/update/{id}")
    public ApiResponse<BookResponse> updateBook(@PathVariable int id,@RequestBody BookRequest bookRequest){
        return ApiResponse.success("updated data successfully", bookService.updateBook(id,bookRequest));
    }

    @DeleteMapping("/delete/{id}")
    public ApiResponse<String> deleteBook(@PathVariable int id){
        return ApiResponse.success("delete data successfully",bookService.deleteBook(id) );
    }
}
