package com.example.Department_Service.repository;

import com.example.Department_Service.entity.department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface department_repo extends JpaRepository<department,Integer> {

    @Query("select e from department e where department_id=:x")
    public department findBydepartment_id(@Param("x") int id);

}
