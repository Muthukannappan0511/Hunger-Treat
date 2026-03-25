package com.rvz.app.controller;


import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rvz.app.entity.HotelInformation;
import com.rvz.app.service.HotelService;

@RestController
@RequestMapping("/api/hotel")
@CrossOrigin(origins = "http://localhost:5173")
public class HotelController {

    private final HotelService hotelService;

    public HotelController(HotelService hotelService) {
        this.hotelService = hotelService;
    }

    @GetMapping("/list")
    public List<HotelInformation> listAll() {
        return hotelService.listAll();
    }

   
    @GetMapping("/{type}")
    public List<HotelInformation> byType(@PathVariable String type) {
        return hotelService.listByType(type);
    }
}