package com.example.springdatajpa.service;

import com.example.springdatajpa.model.MyDTO;
import com.example.springdatajpa.repsitory.MyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class MyService {
    @Autowired
    private MyRepository repository;
    public void save(MyDTO dto) {
        System.out.println("Service layer...");
        repository.save(dto);
    }
    public MyDTO getDTO(int id){
        System.out.println("Service layer...");
        MyDTO dto = repository.findById(id).orElse(null);
        return dto;
    }
    public MyDTO update(int id, String name) {
        MyDTO myDTO = repository.findById(id).orElse(null);
        if (myDTO!=null){
            myDTO.setName(name);
            return repository.save(myDTO);
        } else{
            return  null;
        }
    }
    public void delete(int id) {
        repository.deleteById(id);
    }
}
