package com.example.democss.Repository;

import com.example.democss.model.Member;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberRepository extends JpaRepository<Member, Integer> {
    Member findByAccount(String account);
    Member findByAccountAndPassword(String account, String password);
}