package org.elan.authservice.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("rest")
public class ApplicationController {
    @GetMapping("/welcome/getMessage")
    public String greeting() {
        return "Welcome to my page";
    }

    @GetMapping("/welcome/productPage")
    public String productGreeting() {
        return "Welcome to my products";
    }

    @GetMapping("/products/getAllProducts")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public List<String> getProducts() {
        return List.of("Table", "Chair", "Mouse", "Computer");
    }

    @GetMapping("/products/getProducts/{id}")
    @PreAuthorize("hasAuthority('ROLE_USER')")
    public String getProduct(@PathVariable String id) {
        return "Table";
    }
}
