package com.example.librarymanagementspring.service;

import com.example.librarymanagementspring.model.Category;
import com.example.librarymanagementspring.model.Member;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface MemberService {


    List<Member> findAll();



    void deleteById(Long id) ;


}



