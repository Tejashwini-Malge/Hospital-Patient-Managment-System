package com.hospital.hospital_backend.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.security.Principal;

@Controller
public class HelloController {

    @GetMapping("/hello")
    public String sayHello(Model model, Principal principal) {
        model.addAttribute("username", principal.getName());
        return "hello"; // this should map to hello.html
    }
}
