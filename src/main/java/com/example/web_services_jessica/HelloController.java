package com.example.web_services_jessica;

import org.springframework.web.bind.annotation.*;

@RestController
//@RequestMapping("/hello")
public class HelloController {

    private String CURRENT_NAME = "einstein";
    @GetMapping("/hello")
    public String sayHello(){
        return "Hello, I'm Exel";
    }

    @GetMapping ("/myname")
    public String createName(@RequestParam String name){

        return "Hello, I'm " + name;
    }
    @PostMapping ("/myname")
    public String create(@RequestBody String name){
        this.CURRENT_NAME = name;
         return "Hello, I'm " + name ;
    }
}
