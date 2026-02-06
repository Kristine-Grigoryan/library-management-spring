package com.example.librarymanagementspring.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
@Table(name= "category")
public class Category {


        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private int id;


        private String name;
        private String descrition;

        @OneToMany(mappedBy = "category",cascade= CascadeType.ALL)
           private List<Book>books;

}


