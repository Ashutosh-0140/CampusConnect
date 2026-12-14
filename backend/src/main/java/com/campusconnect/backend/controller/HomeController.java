package com.campusconnect.backend.controller;

import com.campusconnect.backend.model.ApplicationInfo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
    @GetMapping("/api/home")
    public String home(){
        return "Welcome to campus connect";
    }

    @GetMapping("/api/info")
    public ApplicationInfo getInfo() {
        return new ApplicationInfo(
                "CampusConnect",
                "Placement Management System",
                "Running",
                "1.0"
    );
    }
}
