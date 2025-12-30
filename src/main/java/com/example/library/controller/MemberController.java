package com.example.library.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.library.model.Member;
import com.example.library.service.MemberService;

@RestController
@RequestMapping("/members")
public class MemberController {

    @Autowired
    private MemberService service;

    // POST - Add member
    @PostMapping
    public Member addMember(@RequestBody Member member) {
        return service.saveMember(member);
    }

    // GET - Get ALL members
    @GetMapping
    public List<Member> getMembers() {
        return service.getAllMembers();
    }

    // GET - Get member by ID
    @GetMapping("/{id}")
    public Member getMember(@PathVariable int id) {
        return service.getMemberById(id);
    }

    // PUT - Update member
    @PutMapping("/{id}")
    public Member updateMember(@PathVariable int id, @RequestBody Member member) {
        member.setMemberId(id);
        return service.saveMember(member);
    }

    // DELETE - Delete member
    @DeleteMapping("/{id}")
    public String deleteMember(@PathVariable int id) {
        service.deleteMember(id);
        return "Member deleted with ID: " + id;
    }
}
