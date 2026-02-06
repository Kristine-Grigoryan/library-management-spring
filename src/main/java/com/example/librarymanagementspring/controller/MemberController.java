package com.example.librarymanagementspring.controller;

import com.example.librarymanagementspring.model.Member;
import com.example.librarymanagementspring.repository.MemberRepository;
import com.example.librarymanagementspring.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class MemberController {


    private final MemberService memberService;


   @GetMapping
    public String ListMembers(Model model){
    model.addAttribute(memberService.findAll());
         return "membersList";

        }
    @GetMapping("/add/members")
    public  String showAddMemberForm(Model model) {
        model.addAttribute("member", new Member());
        return "addmember";
    }


    @GetMapping("/members/delete")
    public String deleteMember(@RequestParam("id") long id) {
        memberService.deleteById(id);
        return "redirect:/members";

    }
}

