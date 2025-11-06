package com.helloworld.apidemo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ApiDemoController {

    //http://localhost:8080/hello-world
    @GetMapping("/hello-world") // Maps the Get request from the browser to the method
    public String helloWorld(){
        return "Hello World! This is my first RESTful API";
    }

}
