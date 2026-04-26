package org.example.gp.service;


import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import org.example.gp.dto.HotelCreateDto;
import org.example.gp.dto.HotelFullDto;
import org.example.gp.dto.HotelShortDto;
import org.example.gp.entity.Hotel;
import org.example.gp.mapper.HotelMapper;
import org.example.gp.observer.HotelObserver;
import org.example.gp.observer.HotelSubject;
import org.example.gp.repository.HotelRepository;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
@Transactional
public class HotelServiceImpl implements HotelService, HotelSubject {

    private final HotelRepository hotelRepository;
    private final HotelMapper hotelMapper;
    private final List<HotelObserver> observers = new ArrayList<>();

    public HotelServiceImpl(HotelRepository hotelRepository,
                            HotelMapper hotelMapper,
                            List<HotelObserver> observers) {
        this.hotelRepository = hotelRepository;
        this.hotelMapper = hotelMapper;
        this.observers.addAll(observers);
    }

    @Override
    public void addObserver(HotelObserver observer) {
        observers.add(observer);
    }

    @Override
    public void notifyHotelCreated(Hotel hotel) {
        observers.forEach(o -> o.onHotelCreated(hotel));
    }

    @Override
    @Transactional(readOnly = true)
    public List<HotelShortDto> getAll() {
        return hotelRepository.findAll().stream()
                .map(hotelMapper::toShortDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public HotelFullDto getById(Long id) {
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Hotel not found: " + id));
        return hotelMapper.toFullDto(hotel);
    }

    @Override
    @Transactional(readOnly = true)
    public List<HotelShortDto> search(String name, String brand, String city, String country, List<String> amenities) {
        Specification<Hotel> spec = buildSpecification(name, brand, city, country, amenities);
        return hotelRepository.findAll(spec).stream()
                .map(hotelMapper::toShortDto)
                .toList();
    }

    private Specification<Hotel> buildSpecification(String name, String brand, String city,
                                                    String country, List<String> amenities) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (name != null && !name.isBlank()) {
                predicates.add(cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%"));
            }
            if (brand != null && !brand.isBlank()) {
                predicates.add(cb.like(cb.lower(root.get("brand")), "%" + brand.toLowerCase() + "%"));
            }
            if (city != null && !city.isBlank()) {
                predicates.add(cb.like(cb.lower(root.get("address").get("city")), "%" + city.toLowerCase() + "%"));
            }
            if (country != null && !country.isBlank()) {
                predicates.add(cb.like(cb.lower(root.get("address").get("country")), "%" + country.toLowerCase() + "%"));
            }
            if (amenities != null && !amenities.isEmpty()) {
                Join<Hotel, String> join = root.join("amenities", JoinType.LEFT);
                predicates.add(join.in(amenities));
                query.distinct(true);
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }

    @Override
    public HotelShortDto create(HotelCreateDto dto) {
        Hotel hotel = hotelMapper.fromCreateDto(dto);
        Hotel saved = hotelRepository.save(hotel);
        notifyHotelCreated(saved);
        return hotelMapper.toShortDto(saved);
    }

    @Override
    public void addAmenities(Long id, List<String> amenities) {
        Optional<Hotel> optionalHotel = hotelRepository.findById(id);
        if (optionalHotel.isPresent()) {
            Hotel hotel = optionalHotel.get();
            if (amenities != null) {
                hotel.getAmenities().addAll(amenities);
                hotelRepository.save(hotel);
            }
            else throw new IllegalArgumentException(amenities.toString());
        } else {
            throw new NoSuchElementException("Hotel not found: " + id);
        }

    }

    @Override
    @Transactional(readOnly = true)
    public Map<String, Long> histogram(String param) {
        List<Hotel> hotels = hotelRepository.findAll();

        return switch (param.toLowerCase()) {
            case "brand" -> hotels.stream()
                    .map(Hotel::getBrand)
                    .filter(Objects::nonNull)
                    .collect(Collectors.groupingBy(b -> b, Collectors.counting()));
            case "city" -> hotels.stream()
                    .map(h -> h.getAddress() != null ? h.getAddress().getCity() : null)
                    .filter(Objects::nonNull)
                    .collect(Collectors.groupingBy(c -> c, Collectors.counting()));
            case "country" -> hotels.stream()
                    .map(h -> h.getAddress() != null ? h.getAddress().getCountry() : null)
                    .filter(Objects::nonNull)
                    .collect(Collectors.groupingBy(c -> c, Collectors.counting()));
            case "amenities" -> hotels.stream()
                    .flatMap(h -> h.getAmenities().stream())
                    .collect(Collectors.groupingBy(a -> a, Collectors.counting()));
            default -> throw new IllegalArgumentException("Unsupported histogram param: " + param);
        };
    }
}

