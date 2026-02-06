package com.example.librarymanagementspring.service.impl;

import com.example.librarymanagementspring.model.Book;
import com.example.librarymanagementspring.model.Category;
import com.example.librarymanagementspring.repository.BookRepository;
import com.example.librarymanagementspring.repository.CategoryRepository;
import com.example.librarymanagementspring.service.BookService;
import com.jetbrains.exported.JBRApi;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class BookServiceImpl  implements BookService {


    private final BookRepository bookRepository;
    private final CategoryRepository categoryRepository;


    @Override
    public List<Book> findAll() {
        return bookRepository.findAll();
    }

    @Override
    public Book save(Book book) {
        return bookRepository.save(book);


    }

    @Override
    public List<Book> findByCategory(Category category) {
        return bookRepository.findByCategories(category);

    }



}
