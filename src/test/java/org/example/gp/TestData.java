package org.example.gp;

import org.example.gp.dto.HotelCreateDto;
import org.example.gp.dto.HotelFullDto;

public class TestData {

    public static HotelCreateDto sampleHotel() {
        HotelCreateDto dto = new HotelCreateDto();
        dto.setName("Hilton Test");
        dto.setDescription("Test hotel description");
        dto.setBrand("Hilton");

        HotelFullDto.AddressDto address = new HotelFullDto.AddressDto();
        address.setHouseNumber(1);
        address.setStreet("Main Street");
        address.setCity("Minsk");
        address.setCountry("Belarus");
        address.setPostCode("220000");
        dto.setAddress(address);

        HotelFullDto.ContactsDto contacts = new HotelFullDto.ContactsDto();
        contacts.setPhone("+375 29 111-11-11");
        contacts.setEmail("test@test.com");
        dto.setContacts(contacts);

        HotelFullDto.ArrivalTimeDto time = new HotelFullDto.ArrivalTimeDto();
        time.setCheckIn("14:00");
        time.setCheckOut("12:00");
        dto.setArrivalTime(time);

        return dto;
    }
}
