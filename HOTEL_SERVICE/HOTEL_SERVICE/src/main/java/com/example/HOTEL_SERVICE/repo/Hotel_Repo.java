package com.example.HOTEL_SERVICE.repo;

import com.example.HOTEL_SERVICE.entity.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface Hotel_Repo extends JpaRepository<Hotel,String> {
/*
    @Query("select e from hotel e where hotel_id=:X")
    Optional<Hotel> findByhotel_id(@Param("X") String s);*/

 /*   @Query("select e from hotel e where hotel_id=:X")
    Optional<Hotel> findByhotel_id(@Param("X") String s);*/
}
