package com.formation.livresapi.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        return "Bonjour !";
    }
    @GetMapping("/hello/nom")
    public String helloNom(@RequestParam String nom) {
        return "Bonjour " + nom + " !";
    }
    @GetMapping("/hello/age")
    public String helloAge(@RequestParam int age) {
        return "Vous avez " + age + " ans.";
    }
}
