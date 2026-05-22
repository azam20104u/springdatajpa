package com.example.springdatajpa.controller;

import com.example.springdatajpa.model.MyDTO;
import com.example.springdatajpa.service.MyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class MyController {
    @Autowired
    private MyService service;

    public void save(MyDTO dto){
        System.out.println("Controller layer...");
        service.save(dto);
    }

    public MyDTO getDTO(int id){
        System.out.println("Controller layer...");
        MyDTO dto = service.getDTO(id);
       return dto;
    }

    public MyDTO update(int id, String name) {
        return service.update(id,name);
    }

    public void delete(int id) {
        service.delete(id);
    }
}
