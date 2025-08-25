package com.devsenior.julian.Excepciones;

public class ClientNotFountException extends RuntimeException{

    public ClientNotFountException(String message){
        super(message);
    }
}