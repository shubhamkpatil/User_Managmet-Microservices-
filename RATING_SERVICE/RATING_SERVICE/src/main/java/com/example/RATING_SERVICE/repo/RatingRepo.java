package com.example.RATING_SERVICE.repo;

import com.example.RATING_SERVICE.entiry.Rating;
import jakarta.persistence.criteria.CriteriaBuilder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@Repository
public interface RatingRepo extends JpaRepository<Rating, String>{

     /*   @Query("select e from rating e where ratingId=:X")
        Optional<Rating> findByratingId(@Param("X") String s);*/
}