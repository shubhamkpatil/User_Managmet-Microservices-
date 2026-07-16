package com.example.Department_Service.controller;

import com.example.Department_Service.entity.department;
import com.example.Department_Service.service.department_service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
        @RequestMapping("/department")
public class departmentcontroller {

    @Autowired
    department_service service;


    @GetMapping("/")
    public String home() {
        return "Department Service is running";
    }
    //pos
    @PostMapping
    public department  create(@RequestBody department dept)
    {
       department d= service.create(dept);
        return d;
    }

    //get
    @GetMapping("/{id}")
    public department getid(@PathVariable int id)
    {
       department d= service.get(id);
        return d;
    }

    @GetMapping
    public List<department>  getall()
    {
         List<department>  list=service.getall();
         return list;

    }

    @DeleteMapping("/{id}")
    public void deletebyid(@PathVariable int id)
    {
        service.delte(id);

    }

    @DeleteMapping
    public void deleteAll()
    {
        service.deleteAll();
    }

    @PatchMapping("/{id}")
    public department patchdept(@PathVariable int id,@RequestBody department dept)
    {
        return  service.updatedept(id,dept);
    }




}

