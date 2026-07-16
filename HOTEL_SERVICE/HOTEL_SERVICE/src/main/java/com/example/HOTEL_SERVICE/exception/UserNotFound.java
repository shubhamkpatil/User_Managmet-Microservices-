package com.example.HOTEL_SERVICE.exception;

public class UserNotFound extends RuntimeException{

    public UserNotFound(String str)
    {
        super(str);
    }
}
