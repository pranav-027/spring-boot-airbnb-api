package com.prav.coding.airBnb.factory;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class RestResponseFactory {


    public static <T> ResponseEntity<T> buildOkResponse(T object){
        return ResponseEntity.ok(object);
    }

    public static <T> ResponseEntity<T> buildCreatedResponse(T object){
        return new ResponseEntity<>(object, HttpStatus.CREATED);
    }

    public static <T> ResponseEntity<T> buildSuccessNoContent(){
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    public static <T> ResponseEntity<T> buildNotFoundResponse(T object){
        return new ResponseEntity<>(object, HttpStatus.NOT_FOUND);
    }

}

