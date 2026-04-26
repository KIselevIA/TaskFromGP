package org.example.gp.observer;


import org.example.gp.entity.Hotel;

public interface HotelSubject {
    void addObserver(HotelObserver observer);
    void notifyHotelCreated(Hotel hotel);
}
