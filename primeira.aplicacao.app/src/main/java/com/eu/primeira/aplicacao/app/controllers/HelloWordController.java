package com.eu.primeira.aplicacao.app.controllers;

import com.eu.primeira.aplicacao.app.domain.User;
import com.eu.primeira.aplicacao.app.service.HelloWordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/hello-word")
public class HelloWordController {

    @Autowired
    private HelloWordService helloWordService;

    public HelloWordController(HelloWordService helloWordService) {
        this.helloWordService = helloWordService;
    }

    @GetMapping
    public String helloWord(){
        return helloWordService.helloWord("User");
    }

    @PostMapping("/{id}")
    public   String helloWord(@PathVariable("id") String id @RequestBody User body){
    return "hello "+ body.getName() + id;
}




}
