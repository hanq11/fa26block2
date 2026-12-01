package com.example.sd21303jav203.buoi11.repository;

import com.example.sd21303jav203.buoi11.entity.TacGia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TacGiaRepository extends JpaRepository<TacGia, Integer> {
}
