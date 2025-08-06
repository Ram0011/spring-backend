package com.flatbuddy.backend.service;

import com.flatbuddy.backend.dto.PropertyRequest;
import com.flatbuddy.backend.entity.City;
import com.flatbuddy.backend.entity.Property;
import com.flatbuddy.backend.repository.CityRepository;
import com.flatbuddy.backend.repository.PropertyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Service
public class PropertyService {

    @Autowired
    private PropertyRepository propertyRepository;

    @Autowired
    private CloudinaryService cloudinaryService;

    @Autowired
    private CityRepository cityRepository;

    public Property createProperty(PropertyRequest request) throws IOException {
        List<String> urls = cloudinaryService.uploadImages(request.getImages());

        City city = cityRepository.findById(request.getCityid())
                .orElseThrow(() -> new RuntimeException("Invalid city ID"));

        Property property = Property.builder()
                .capacity(request.getCapacity())
                .flattype(request.getFlatType())
                .location(request.getLocation())
                .amenities(request.getAmenities())
                .photos(String.join(",", urls))
                .rent(request.getRent())
                .city(city)
                .build();

        return propertyRepository.save(property);
    }
}
