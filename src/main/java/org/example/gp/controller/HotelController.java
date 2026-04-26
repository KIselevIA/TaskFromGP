package org.example.gp.controller;


import org.example.gp.dto.HotelCreateDto;
import org.example.gp.dto.HotelFullDto;
import org.example.gp.dto.HotelShortDto;
import org.example.gp.service.HotelService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/property-view")
public class HotelController {

    private final HotelService hotelService;

    public HotelController(HotelService hotelService) {
        this.hotelService = hotelService;
    }

    @GetMapping("/hotels")
    public List<HotelShortDto> getAllHotels() {
        return hotelService.getAll();
    }

    @GetMapping("/hotels/{id}")
    public HotelFullDto getHotel(@PathVariable Long id) {
        return hotelService.getById(id);
    }

    @GetMapping("/search")
    public List<HotelShortDto> searchHotels(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String brand,
            @RequestParam(required = false) String city,
            @RequestParam(required = false) String country,
            @RequestParam(required = false) List<String> amenities
    ) {
        if (name == null && brand == null && city == null && country == null && (amenities == null || amenities.isEmpty())) {
            throw new IllegalArgumentException("Добавите параметр для поиска");
        }
        return hotelService.search(name, brand, city, country, amenities);
    }

    @PostMapping("/hotels")
    public HotelShortDto createHotel(@RequestBody HotelCreateDto dto) {
        return hotelService.create(dto);
    }

    @PostMapping("/hotels/{id}/amenities")
    public void addAmenities(@PathVariable Long id, @RequestBody List<String> amenities) {
        hotelService.addAmenities(id, amenities);
    }

    @GetMapping("/histogram/{param}")
    public Map<String, Long> histogram(@PathVariable String param) {
        return hotelService.histogram(param);
    }
}
