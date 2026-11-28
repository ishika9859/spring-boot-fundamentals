package com.ishika.FirstSpringBoot;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String showHello(){
        return "Hello World";       //when sending the response this particular string was packed into ah Http response
                                    //and was shown onto tha browser
    }
}
