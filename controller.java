package com.student.app.controller;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
@Controller
 @RequestMapping("/page")
public class controller {
    @GetMapping("/home")
    public String homePage()
    { 
        
       return "students/home.html";
    }

    @PostMapping
    public String demo()
    {
        return "students/home.html";
    }
  
}

// @Controller
