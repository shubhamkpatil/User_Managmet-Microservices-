package com.example.RATING_SERVICE.service;

import com.example.RATING_SERVICE.entiry.Rating;
import com.example.RATING_SERVICE.repo.RatingRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class Rating_Service {

    @Autowired
    RatingRepo repo;

    public  Rating getRating(String id)
    {
        return repo.findById(id).get();

    }
    public List<Rating>  getAll()
    {
        return repo.findAll();
    }
    public Rating createRating(Rating rating)
    {
        //String id=String.valueOf(UUID.randomUUID());
        rating.setRatingId(rating.getRatingId());
       return repo.save(rating);
    }

    public Rating patch(String id, Rating hotel)
    {
        Rating rate=repo.findById(id).get();

        rate.setRating(hotel.getRating());

       return repo.save(rate);

    }


}
