package com.example.HOTEL_SERVICE.service;

import com.example.HOTEL_SERVICE.entity.Hotel;
import com.example.HOTEL_SERVICE.exception.UserNotFound;
import com.example.HOTEL_SERVICE.repo.Hotel_Repo;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class Hotel_service {

    @Autowired
    Hotel_Repo repo;

    public List<Hotel> getall()
    {
        List<Hotel> hotels=repo.findAll();
        return hotels;

    }


    public Hotel get(String id)
    {
        System.out.println("in hotel service"+id);
        return repo.findById(id).orElseThrow(()->  {throw new UserNotFound("Usre Not Found");
        }
        );
    }

    public Hotel createHotel(Hotel hotel)
    {
        //String id= String.valueOf(UUID.randomUUID());
        hotel.setHotel_id(hotel.getHotel_id());
        return repo.save(hotel);
    }

    public Hotel patchHotel(String id,Hotel hotel)
    {
      Hotel h=  repo.findById(id).get();

      h.setHotel_name(hotel.getHotel_name());
      h.setAddress(hotel.getAddress());

      return repo.save(h);
    }


}
