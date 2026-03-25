package com.rvz.app.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rvz.app.entity.FoodInformation;
import com.rvz.app.service.FoodService;

@RestController
@RequestMapping("/api/food")
@CrossOrigin(origins = "http://localhost:5173")
public class FoodController {

    private final FoodService foodService;

    public FoodController(FoodService foodService) {
        this.foodService = foodService;
    }
    @GetMapping("/hotel/{id}")
    public List<FoodInformation> byHotel(@PathVariable("id") Long hotelId) {
        return foodService.getByHotel(hotelId);
    }
    @GetMapping("/name/{name}")
    public List<FoodInformation> byName(@PathVariable String name) {
        return foodService.searchByName(name);
    }
}