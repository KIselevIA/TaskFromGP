package org.example.gp;

import org.example.gp.dto.HotelCreateDto;
import org.example.gp.dto.HotelFullDto;
import org.example.gp.dto.HotelShortDto;
import org.example.gp.entity.Hotel;
import org.example.gp.repository.HotelRepository;
import org.example.gp.service.HotelService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
class HotelServiceTests {

    @Autowired
    private HotelService hotelService;

    @Autowired
    private HotelRepository hotelRepository;

    @Test
    void createHotel_savesToDb() {
        HotelCreateDto dto = TestData.sampleHotel();
        Long id = hotelService.create(dto).getId();
        Hotel saved = hotelRepository.findById(id).orElseThrow();
        assertThat(saved.getName()).isEqualTo("Hilton Test");
    }

    @Test
    void searchHotelbyId_savesToDb() {
        HotelCreateDto hotel = TestData.sampleHotel();
        HotelShortDto hotel1 = hotelService.create(hotel);
        assertThat(hotelService.getById(hotel1.getId()).getName()).isEqualTo(hotel.getName());
    }

    @Test
    void addAmenities_addsCorrectly() {
        Long id = hotelService.create(TestData.sampleHotel()).getId();
        hotelService.addAmenities(id, java.util.List.of("WiFi", "Parking"));
        Hotel saved = hotelRepository.findById(id).orElseThrow();
        assertThat(saved.getAmenities())
                .containsExactlyInAnyOrder("WiFi", "Parking");
    }
}
