package com.rvz.app.controller;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.rvz.app.entity.FoodInformation;
import com.rvz.app.entity.HotelInformation;
import com.rvz.app.service.FoodService;

@WebMvcTest(FoodController.class)
class FoodControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private FoodService foodService;

    // Mock Hotel Object
    private HotelInformation mockHotel() {
        HotelInformation h = new HotelInformation();
        h.setId(101L);
        h.setHotelName("Test Hotel");
        return h;
    }

    @Test
    void testGetByHotel() throws Exception {
        HotelInformation hotel = mockHotel();

        List<FoodInformation> foodList = Arrays.asList(
                new FoodInformation(1L, "Biriyani", "Spicy Chicken Biryani", 150.0, hotel),
                new FoodInformation(2L, "Fried Rice", "Veg Fried Rice", 120.0, hotel)
        );

        when(foodService.getByHotel(101L)).thenReturn(foodList);

        mockMvc.perform(get("/api/food/hotel/101"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].itemName").value("Biriyani"))
                .andExpect(jsonPath("$[0].description").value("Spicy Chicken Biryani"))
                .andExpect(jsonPath("$[1].itemName").value("Fried Rice"));
    }

    @Test
    void testSearchByName() throws Exception {
        HotelInformation hotel = mockHotel();

        List<FoodInformation> result = Arrays.asList(
                new FoodInformation(3L, "Pizza", "Cheese Pizza", 250.0, hotel)
        );

        when(foodService.searchByName("Pizza")).thenReturn(result);

        mockMvc.perform(get("/api/food/name/Pizza"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].itemName").value("Pizza"))
                .andExpect(jsonPath("$[0].description").value("Cheese Pizza"))
                .andExpect(jsonPath("$[0].price").value(250.0));
    }
}