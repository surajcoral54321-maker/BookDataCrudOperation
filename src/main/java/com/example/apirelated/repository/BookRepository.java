package com.example.apirelated.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.apirelated.entities.BookEntities;

public interface BookRepository extends JpaRepository <BookEntities ,Integer> {
    BookEntities findById(int id);
    
}
