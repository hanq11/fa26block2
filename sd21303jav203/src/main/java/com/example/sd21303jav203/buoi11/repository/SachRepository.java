package com.example.sd21303jav203.buoi11.repository;

import com.example.sd21303jav203.buoi11.entity.Sach;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SachRepository extends JpaRepository<Sach, Integer> {
    // CRUD -> JPA tu ho tro(k can phai ghi)
}
