package com.hexa.Automobile.Insurance.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/officer")
public class OfficerController {

    @GetMapping("/hello")
    public ResponseEntity<String> helloOfficer() {
        return ResponseEntity.ok("Hello Officer!");
    }
}
