package com.hexa.Automobile.Insurance.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customer")
public class CustomerController {

    @GetMapping("/hello")
    public ResponseEntity<String> helloCustomer() {
        return ResponseEntity.ok("Hello Customer! You are authenticated.");
    }
}
