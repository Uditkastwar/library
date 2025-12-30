package com.example.library.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.library.model.Member;
import com.example.library.repository.MemberRepository;

@Service
public class MemberService {

    @Autowired
    private MemberRepository repository;

    // CREATE / UPDATE
    public Member saveMember(Member member) {
        return repository.save(member);
    }

    // READ ALL
    public List<Member> getAllMembers() {
        return repository.findAll();
    }

    // READ BY ID
    public Member getMemberById(int id) {
        return repository.findById(id).orElse(null);
    }

    // DELETE
    public void deleteMember(int id) {
        repository.deleteById(id);
    }
}
