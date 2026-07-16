package com.example.RATING_SERVICE.controller;

import com.example.RATING_SERVICE.entiry.Rating;
import com.example.RATING_SERVICE.service.Rating_Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ratingservice")
public class RatingController {

    @Autowired
    Rating_Service service;

    @GetMapping("/{id}")
    public Rating getRating(@PathVariable String id)
    {
       Rating rate=service.getRating(id);
       return rate;

    }

    @GetMapping
    public List<Rating> getRatingAll()
    {
        List<Rating> rate=
                service.getAll();
        return rate;

    }
    @PostMapping
    public Rating create(@RequestBody Rating rate)
    {
        System.out.println("POST METHOD HIT");
       Rating rat= service
                .createRating(rate);
       return
                rat;
    }

    @PatchMapping
    public Rating patchupadate(@PathVariable String id,@RequestBody Rating rate)
    {
        Rating ra=service.patch(id,rate);

        return ra;

    }


}
