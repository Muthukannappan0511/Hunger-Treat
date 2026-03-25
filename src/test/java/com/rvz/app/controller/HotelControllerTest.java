package com.rvz.app.controller;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.rvz.app.entity.HotelInformation;
import com.rvz.app.service.HotelService;

@WebMvcTest(HotelController.class)
class HotelControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private HotelService hotelService;
    private HotelInformation hotel(Long id, String name, String type) {
        HotelInformation h = new HotelInformation();
        h.setId(id);
        h.setHotelName(name);
        h.setType(type);
        return h;
    }
    @Test
    void testListAllHotels() throws Exception {

        List<HotelInformation> hotels = List.of(
                hotel(1L, "Park Hotel", "Veg"),
                hotel(2L, "Grand Palace", "Non-Veg")
        );

        when(hotelService.listAll()).thenReturn(hotels);

        mockMvc.perform(get("/api/hotel/list"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].hotelName").value("Park Hotel"))
                .andExpect(jsonPath("$[1].hotelName").value("Grand Palace"));
    }
    @Test
    void testListByType() throws Exception {

        List<HotelInformation> hotels = List.of(
                hotel(3L, "Veg Express", "Veg")
        );

        when(hotelService.listByType("Veg")).thenReturn(hotels);

        mockMvc.perform(get("/api/hotel/Veg"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].hotelName").value("Veg Express"))
                .andExpect(jsonPath("$[0].type").value("Veg"));
    }
}