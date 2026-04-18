package com.adviceapp.advice_app.controller;


import com.adviceapp.advice_app.dto.adviceresponse;
import com.adviceapp.advice_app.service.adviceservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@CrossOrigin(origins = "*")
@RestController
public class advice_controller {


    @Autowired
    public adviceservice service;

    @GetMapping(path = "/getrandomadvice")
    public adviceresponse getrandomadvice (){
        return this.service.getrandomadvice();
    }
}
