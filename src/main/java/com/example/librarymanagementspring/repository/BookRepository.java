package com.example.librarymanagementspring.repository;

import com.example.librarymanagementspring.model.Book;
import com.example.librarymanagementspring.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;


import java.util.List;

public interface  BookRepository  extends JpaRepository<Book,Long> {


    @Query("select  b from Book  b join b.category sk where sk= :category" )
    List<Book> findByCategories(Category category);
}







