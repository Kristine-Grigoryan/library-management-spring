package com.example.librarymanagementspring.service.impl;

import com.example.librarymanagementspring.model.Category;
import com.example.librarymanagementspring.model.Member;
import com.example.librarymanagementspring.repository.MemberRepository;

import com.example.librarymanagementspring.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MemberImpl implements MemberService {


    private final MemberRepository memberRepository;


    @Override
    public List<Member> findAll() {
        return memberRepository.findAll();
    }



    @Override
    public void  deleteById(Long id){
        memberRepository.deleteById(id );
    }

}






