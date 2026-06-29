package com.food;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/menu")
public String menu() {
    return "menu";
}

@GetMapping("/tiffins")
public String tiffins() {
    return "tiffins";
}

@GetMapping("/lunch")
public String lunch() {
    return "lunch";
}

@GetMapping("/dinner")
public String dinner() {
    return "dinner";
}

@GetMapping("/fastfood")
public String fastfood() {
    return "fastfood";
}

@GetMapping("/snacks")
public String snacks() {
    return "snacks";
}

@GetMapping("/starters")
public String starters() {
    return "starters";
}

@GetMapping("/desserts")
public String desserts() {
    return "desserts";
}

@GetMapping("/sweets")
public String sweets() {
    return "sweets";
}

@GetMapping("/juices")
public String juices() {
    return "juices";
}

@GetMapping("/beverages")
public String beverages(){
    return "beverages";
}

@GetMapping("/chocolates")
public String chocolates(){
    return "chocolates";
}


@GetMapping("/cart")
public String cart() {
    return "cart";
}

@GetMapping("/login")
public String login() {
    return "login";
}

@GetMapping("/register")
public String register() {
    return "register";
}

@GetMapping("/order")
public String order() {
    return "order";
}

}