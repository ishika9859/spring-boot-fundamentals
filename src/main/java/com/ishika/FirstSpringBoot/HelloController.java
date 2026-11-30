package com.ishika.FirstSpringBoot;

import org.springframework.web.bind.annotation.*;

@RestController
public class HelloController {

    @GetMapping("/hello/{name}")
    public HelloResponse helloParam(@PathVariable String name){
        return new HelloResponse("Hello, " + name + " You are learning Path Variables broooo");
    }

    @GetMapping("/hello")
    public HelloResponse showHello(){
        return new HelloResponse("Hello World !");       //when sending the response this particular string was packed into ah Http response
                                    //and was shown onto tha browser
    }

    @PostMapping("/hello")
    public HelloResponse showHello(@RequestBody String name){
        return new HelloResponse("Hello " + name + " !");
    }
}
