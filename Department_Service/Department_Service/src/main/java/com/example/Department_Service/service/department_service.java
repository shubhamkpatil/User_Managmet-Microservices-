package com.example.Department_Service.service;

import com.example.Department_Service.entity.department;
import com.example.Department_Service.repository.department_repo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.client.RestTemplate;

import java.util.List;
@Service
public class department_service {

    @Autowired
    department_repo repo;


    //Post
    public department create(department dept)
    {
       return repo.save(dept);
    }
    //get
    public department get(int id)
    {
        department dept= repo.findById(id).get();
        return dept;

    }

    //getall
    public List<department> getall()
    {
      List<department> list=  repo.findAll();
      return
              list;

    }


    //deltebyid
       public void delte(int id)
    {
        repo.deleteById(id);
    }
    public void deleteAll()
    {
        repo.deleteAll();
    }

    public department updatedept(int id, department dept)
    {
       department d= repo.findById(id).get();

       d.setDepartment_id(dept.getDepartment_id());
       d.setDepartment_name(dept.getDepartment_name());
       d.setLocation(dept.getLocation());

       return repo.save(d);

    }



}

