package com.example.FirstSpringMVCProject.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller // used for handling request
public class HomeController {

    @RequestMapping("/") // map the request
    public String message(){
        return "home"; //view name
    }

}
