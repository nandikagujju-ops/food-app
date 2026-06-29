package com.food;

import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
public class OrderController {

    @GetMapping("/")
    public String home() {
        return "Food App Running!";
    }

    @PostMapping("/order")
    public String order() {
        return "Order Placed Successfully!";
    }
}