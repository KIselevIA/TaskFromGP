package org.example.gp.mapper;


import org.example.gp.dto.HotelCreateDto;
import org.example.gp.dto.HotelFullDto;
import org.example.gp.dto.HotelShortDto;
import org.example.gp.entity.Address;
import org.example.gp.entity.ArrivalTime;
import org.example.gp.entity.Contacts;
import org.example.gp.entity.Hotel;
import org.springframework.stereotype.Component;

@Component
public class HotelMapper {

    public HotelShortDto toShortDto(Hotel hotel) {
        HotelShortDto dto = new HotelShortDto();
        dto.setId(hotel.getId());
        dto.setName(hotel.getName());
        dto.setDescription(hotel.getDescription());
        if (hotel.getAddress() != null) {
            Address a = hotel.getAddress();
            dto.setAddress(a.getHouseNumber() + " " + a.getStreet() + ", " +
                    a.getCity() + ", " + a.getPostCode() + ", " + a.getCountry());
        }
        if (hotel.getContacts() != null) {
            dto.setPhone(hotel.getContacts().getPhone());
        }
        return dto;
    }

    public HotelFullDto toFullDto(Hotel hotel) {
        HotelFullDto dto = new HotelFullDto();
        dto.setId(hotel.getId());
        dto.setName(hotel.getName());
        dto.setDescription(hotel.getDescription());
        dto.setBrand(hotel.getBrand());
        dto.setAmenities(hotel.getAmenities());

        if (hotel.getAddress() != null) {
            HotelFullDto.AddressDto a = new HotelFullDto.AddressDto();
            a.setHouseNumber(hotel.getAddress().getHouseNumber());
            a.setStreet(hotel.getAddress().getStreet());
            a.setCity(hotel.getAddress().getCity());
            a.setCountry(hotel.getAddress().getCountry());
            a.setPostCode(hotel.getAddress().getPostCode());
            dto.setAddress(a);
        }

        if (hotel.getContacts() != null) {
            HotelFullDto.ContactsDto c = new HotelFullDto.ContactsDto();
            c.setPhone(hotel.getContacts().getPhone());
            c.setEmail(hotel.getContacts().getEmail());
            dto.setContacts(c);
        }

        if (hotel.getArrivalTime() != null) {
            HotelFullDto.ArrivalTimeDto t = new HotelFullDto.ArrivalTimeDto();
            t.setCheckIn(hotel.getArrivalTime().getCheckIn());
            t.setCheckOut(hotel.getArrivalTime().getCheckOut());
            dto.setArrivalTime(t);
        }

        return dto;
    }

    public Hotel fromCreateDto(HotelCreateDto dto) {
        Hotel hotel = new Hotel();
        hotel.setName(dto.getName());
        hotel.setDescription(dto.getDescription());
        hotel.setBrand(dto.getBrand());

        if (dto.getAddress() != null) {
            Address a = new Address();
            a.setHouseNumber(dto.getAddress().getHouseNumber());
            a.setStreet(dto.getAddress().getStreet());
            a.setCity(dto.getAddress().getCity());
            a.setCountry(dto.getAddress().getCountry());
            a.setPostCode(dto.getAddress().getPostCode());
            hotel.setAddress(a);
        }

        if (dto.getContacts() != null) {
            Contacts c = new Contacts();
            c.setPhone(dto.getContacts().getPhone());
            c.setEmail(dto.getContacts().getEmail());
            hotel.setContacts(c);
        }

        if (dto.getArrivalTime() != null) {
            ArrivalTime t = new ArrivalTime();
            t.setCheckIn(dto.getArrivalTime().getCheckIn());
            t.setCheckOut(dto.getArrivalTime().getCheckOut());
            hotel.setArrivalTime(t);
        }

        return hotel;
    }
}
