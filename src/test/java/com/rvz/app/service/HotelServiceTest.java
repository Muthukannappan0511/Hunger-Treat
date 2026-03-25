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

import com.rvz.app.entity.HotelInformation;
import com.rvz.app.repository.HotelRepository;

@ExtendWith(MockitoExtension.class)
class HotelServiceTest {

    @Mock
    private HotelRepository hotelRepo;

    @InjectMocks
    private HotelService hotelService;

    private HotelInformation hotel(Long id, String name, String type) {
        HotelInformation h = new HotelInformation();
        h.setId(id);
        h.setHotelName(name);   
        h.setType(type);        
        return h;
    }

    @BeforeEach
    void resetMocks() {
        clearInvocations(hotelRepo);
    }

    @Test
    void listAll_returnsAllHotels_fromRepository() {
        List<HotelInformation> mocked = List.of(
                hotel(1L, "Park Hotel", "Veg"),
                hotel(2L, "Grand Palace", "Non-Veg")
        );
        when(hotelRepo.findAll()).thenReturn(mocked);

        List<HotelInformation> result = hotelService.listAll();

        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("Park Hotel", result.get(0).getHotelName());

        verify(hotelRepo, times(1)).findAll();
        verifyNoMoreInteractions(hotelRepo);
    }

    @Test
    void listAll_returnsEmpty_whenRepositoryEmpty() {
        when(hotelRepo.findAll()).thenReturn(List.of());

        List<HotelInformation> result = hotelService.listAll();

        assertNotNull(result);
        assertTrue(result.isEmpty());

        verify(hotelRepo).findAll();
        verifyNoMoreInteractions(hotelRepo);
    }

    @Test
    void listByType_returnsFilteredHotels_fromRepository() {
        String type = "Veg";
        List<HotelInformation> mocked = List.of(
                hotel(3L, "Veg Express", "Veg")
        );
        when(hotelRepo.findByTypeIgnoreCase(type)).thenReturn(mocked);

        List<HotelInformation> result = hotelService.listByType(type);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Veg", result.get(0).getType());

        verify(hotelRepo, times(1)).findByTypeIgnoreCase(type);
        verifyNoMoreInteractions(hotelRepo);
    }

    @Test
    void listByType_returnsEmpty_whenNoMatch() {
        String type = "SeaFood";
        when(hotelRepo.findByTypeIgnoreCase(type)).thenReturn(List.of());

        List<HotelInformation> result = hotelService.listByType(type);

        assertNotNull(result);
        assertTrue(result.isEmpty());

        verify(hotelRepo).findByTypeIgnoreCase(type);
        verifyNoMoreInteractions(hotelRepo);
    }
}