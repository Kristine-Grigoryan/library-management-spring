package com.example.librarymanagementspring.controller;

import com.example.librarymanagementspring.model.Book;
import com.example.librarymanagementspring.model.Category;
import com.example.librarymanagementspring.repository.BookRepository;
import com.example.librarymanagementspring.repository.CategoryRepository;
import com.example.librarymanagementspring.service.BookService;
import com.example.librarymanagementspring.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class BookController {


    private final BookService bookService;
    private final CategoryService categoryService;

    @GetMapping("/books")
    public String books(ModelMap modelMap,
                        @RequestParam(value = "categoryid", required = false) Long categoryId) {

        List<Book> result = List.of();
        if (categoryId != null) {
            Category category = categoryService.findById(categoryId);
        }
        modelMap.addAttribute("books", result);
        return "books";

    }

    @GetMapping("/books/add")
    public String addBookPage(ModelMap modelMap) {
        modelMap.addAttribute("categories", categoryService.findAll());
        modelMap.addAttribute("book", new Book());
        return "addBook";
    }

    @PostMapping("/books/add")
    public String addBook(Book book) {
        bookService.save(book);
        return "redirect:/books";

    }


}









