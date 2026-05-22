package com.example.springdatajpa.repsitory;

import com.example.springdatajpa.model.MyDTO;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MyRepository extends JpaRepository<MyDTO,Integer> {
}
