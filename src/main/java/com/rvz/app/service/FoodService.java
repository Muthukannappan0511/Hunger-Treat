package com.rvz.app.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rvz.app.entity.FoodInformation;
import com.rvz.app.repository.FoodRepository;

@Service
public class FoodService {

	@Autowired
    private final FoodRepository foodRepo;

    public FoodService(FoodRepository foodRepo) {
        this.foodRepo = foodRepo;
    }

    public List<FoodInformation> getByHotel(Long hotelId) {
        return foodRepo.findByHotelId(hotelId);
    }

    public List<FoodInformation> searchByName(String name) {
        return foodRepo.findByItemNameContainingIgnoreCase(name);
    }
}