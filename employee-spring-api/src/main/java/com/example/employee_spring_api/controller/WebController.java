package com.example.employee_spring_api.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WebController {

    @GetMapping("/index.page")
    public String serveIndexPage() {
        return "index.html";
    }
}