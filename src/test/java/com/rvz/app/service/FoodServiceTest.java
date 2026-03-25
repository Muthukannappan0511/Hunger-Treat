package com.rvz.app.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.clearInvocations;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.rvz.app.entity.FoodInformation;
import com.rvz.app.repository.FoodRepository;

@ExtendWith(MockitoExtension.class)
class FoodServiceTest {

    @Mock
    private FoodRepository foodRepo;

    @InjectMocks
    private FoodService foodService;

    private FoodInformation food(Long id, String itemName, String desc, double price) {
        FoodInformation f = new FoodInformation();
        f.setId(id);
        f.setItemName(itemName);
        f.setDescription(desc);
        f.setPrice(price);
        return f;
    }

    @BeforeEach
    void resetMocks() {
        clearInvocations(foodRepo);
    }

    @Test
    void getByHotel_returnsList_fromRepository() {
        Long hotelId = 101L;
        List<FoodInformation> mocked =
                List.of(
                        food(1L, "Biriyani", "Spicy", 150.0),
                        food(2L, "Fried Rice", "Veg", 120.0)
                );
        when(foodRepo.findByHotelId(hotelId)).thenReturn(mocked);

        List<FoodInformation> result = foodService.getByHotel(hotelId);

        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("Biriyani", result.get(0).getItemName());
        verify(foodRepo, times(1)).findByHotelId(hotelId);
        verifyNoMoreInteractions(foodRepo);
    }

    @Test
    void getByHotel_returnsEmpty_whenRepoReturnsEmpty() {
        Long hotelId = 999L;
        when(foodRepo.findByHotelId(hotelId)).thenReturn(List.of());

        List<FoodInformation> result = foodService.getByHotel(hotelId);

        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(foodRepo).findByHotelId(hotelId);
        verifyNoMoreInteractions(foodRepo);
    }

    @Test
    void searchByName_returnsList_fromRepository() {
        String name = "Pizza";
        List<FoodInformation> mocked =
                List.of(
                        food(3L, "Pizza", "Cheese", 250.0),
                        food(4L, "Pizza Margherita", "Classic", 275.0)
                );
        when(foodRepo.findByItemNameContainingIgnoreCase(name)).thenReturn(mocked);

        List<FoodInformation> result = foodService.searchByName(name);

        assertNotNull(result);
        assertEquals(2, result.size());
        assertTrue(result.get(0).getItemName().toLowerCase().contains("pizza"));
        verify(foodRepo, times(1)).findByItemNameContainingIgnoreCase(name);
        verifyNoMoreInteractions(foodRepo);
    }

    @Test
    void searchByName_returnsEmpty_whenNoMatch() {
        String name = "SomethingThatDoesNotExist";
        when(foodRepo.findByItemNameContainingIgnoreCase(name)).thenReturn(List.of());

        List<FoodInformation> result = foodService.searchByName(name);

        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(foodRepo).findByItemNameContainingIgnoreCase(name);
        verifyNoMoreInteractions(foodRepo);
    }
}