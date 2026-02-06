package com.example.librarymanagementspring.service;

import com.example.librarymanagementspring.model.Category;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;

@Service
public interface CategoryService {


    List<Category> findAll();

    Category save (Category category);

    Category findById(Long id);

    void deleteById(Long id) ;


}



