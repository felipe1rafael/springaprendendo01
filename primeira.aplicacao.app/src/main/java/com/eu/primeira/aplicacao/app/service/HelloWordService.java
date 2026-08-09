package com.eu.primeira.aplicacao.app.service;


import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;


@Service
public class HelloWordService {


    @GetMapping
    public String helloWord(String name){

        return "Hello, " + name + "!";
    }


}
