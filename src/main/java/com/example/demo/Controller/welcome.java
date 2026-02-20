package com.example.demo.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/welcome")
public class welcome {
    @GetMapping
    public ResponseEntity<?> gretting() {
        return ResponseEntity.status(HttpStatus.OK).body("welcome to docker learning");
    }

}
