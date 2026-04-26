package org.example.gp.dto;


public class HotelCreateDto {

    private String name;
    private String description;
    private String brand;
    private HotelFullDto.AddressDto address;
    private HotelFullDto.ContactsDto contacts;
    private HotelFullDto.ArrivalTimeDto arrivalTime;

    public HotelFullDto.AddressDto getAddress() {
        return address;
    }

    public void setAddress(HotelFullDto.AddressDto address) {
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public HotelFullDto.ContactsDto getContacts() {
        return contacts;
    }

    public void setContacts(HotelFullDto.ContactsDto contacts) {
        this.contacts = contacts;
    }

    public HotelFullDto.ArrivalTimeDto getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(HotelFullDto.ArrivalTimeDto arrivalTime) {
        this.arrivalTime = arrivalTime;
    }
}

