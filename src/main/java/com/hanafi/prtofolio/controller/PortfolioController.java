package com.hanafi.prtofolio.controller;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import com.hanafi.prtofolio.model.Project;

import java.util.List;

@Controller
public class PortfolioController {
    @GetMapping("/")
    public String home() { return "index"; }

    @GetMapping("/api/projects")
    @ResponseBody
    public List<Project> getProjects() {
        return List.of(
            new Project("Portfolio Web", "Spring Boot & Tailwind"),
            new Project("E-Commerce API", "Java 21 & MySQL")
        );
    }
}
