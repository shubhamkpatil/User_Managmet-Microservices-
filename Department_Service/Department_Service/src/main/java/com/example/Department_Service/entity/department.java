package com.example.Department_Service.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class department {
    @Id
            @GeneratedValue(strategy = GenerationType.AUTO)
    int department_id;
    String department_name;
    String location;

}
