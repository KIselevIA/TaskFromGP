package org.example.gp.service;


import org.example.gp.dto.HotelCreateDto;
import org.example.gp.dto.HotelFullDto;
import org.example.gp.dto.HotelShortDto;

import java.util.List;
import java.util.Map;

public interface HotelService {

    List<HotelShortDto> getAll();

    HotelFullDto getById(Long id);

    List<HotelShortDto> search(String name, String brand, String city, String country, List<String> amenities);

    HotelShortDto create(HotelCreateDto dto);

    void addAmenities(Long id, List<String> amenities);

    Map<String, Long> histogram(String param);
}
