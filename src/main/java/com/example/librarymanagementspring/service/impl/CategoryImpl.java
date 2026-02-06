package com.example.librarymanagementspring.service.impl;

import com.example.librarymanagementspring.model.Category;
import com.example.librarymanagementspring.repository.CategoryRepository;
import com.example.librarymanagementspring.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class CategoryImpl implements CategoryService {


    private final CategoryRepository categoryRepository;


    @Override
    public List<Category> findAll() {
        return categoryRepository.findAll();
    }


    @Override
    public Category save(Category category) {
        return categoryRepository.save(category);
    }


    @Override
    public Category findById(Long id) {
        return categoryRepository.findById(id).orElse(null);

    }
    @Override
    public void  deleteById(Long id){
        categoryRepository.deleteById(id );
    }

}






