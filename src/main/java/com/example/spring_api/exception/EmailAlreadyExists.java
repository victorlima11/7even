package com.example.spring_api.exception;

public class EmailAlreadyExists extends RuntimeException{
    public EmailAlreadyExists(){
        super("Email já cadastrado.");
    }
}
