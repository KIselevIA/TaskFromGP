package org.example.gp.observer;


import org.example.gp.entity.Hotel;

public interface HotelObserver {
    void onHotelCreated(Hotel hotel);
}
