package com.example.librarymanagementspring.service;

import com.example.librarymanagementspring.model.Book;
import com.example.librarymanagementspring.model.Category;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface BookService {


    List<Book> findAll();

    Book save (Book book);

    List<Book>findByCategory(Category category);


}




