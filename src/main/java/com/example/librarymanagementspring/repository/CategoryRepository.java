package com.example.librarymanagementspring.repository;

import com.example.librarymanagementspring.model.Book;
import com.example.librarymanagementspring.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Locale;

public interface CategoryRepository extends JpaRepository<Category,Long> {



}

