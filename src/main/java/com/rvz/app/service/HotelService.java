package com.rvz.app.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rvz.app.entity.HotelInformation;
import com.rvz.app.repository.HotelRepository;


@Service
public class HotelService {
    @Autowired
    private final HotelRepository hotelRepo;

    public HotelService(HotelRepository hotelRepo) {
        this.hotelRepo = hotelRepo;
    }

    public List<HotelInformation> listAll() {
        return hotelRepo.findAll();
    }

    public List<HotelInformation> listByType(String type) {
        return hotelRepo.findByTypeIgnoreCase(type);
    }
}
