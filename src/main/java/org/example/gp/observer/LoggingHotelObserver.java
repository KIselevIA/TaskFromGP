package org.example.gp.observer;


import org.example.gp.entity.Hotel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class LoggingHotelObserver implements HotelObserver {

    private static final Logger log = LoggerFactory.getLogger(LoggingHotelObserver.class);


    @Override
    public void onHotelCreated(Hotel hotel) {
        log.info("Hotel created: id={}, name={}", hotel.getId(), hotel.getName());
    }
}

