package com.example.HOTEL_SERVICE.controller;

import com.example.HOTEL_SERVICE.entity.Hotel;
import com.example.HOTEL_SERVICE.service.Hotel_service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/hotelservice")
public class Hotel_controller {

    @Autowired
    Hotel_service service;

    @GetMapping
    public List<Hotel> getAll()
    {
       List<Hotel> hotel= service.getall();

       return hotel;
    }

    @GetMapping("/{id}")
    public Hotel getwithid(@PathVariable  String id)
    {
       Hotel h= service.get(id);
       return h;

    }

    @PostMapping
    public Hotel create(@RequestBody Hotel hotel)
    {
        Hotel ho=service.createHotel(hotel);

        return ho;

    }
    @PatchMapping("/{id}")
    public Hotel update(@PathVariable String id, @RequestBody Hotel hotel)
    {

       Hotel hotels=
               service.patchHotel(id,hotel);
       return hotel;
    }



}
