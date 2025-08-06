package com.flatbuddy.backend.controller;

import com.flatbuddy.backend.dto.PropertyRequest;
import com.flatbuddy.backend.entity.Property;
import com.flatbuddy.backend.service.PropertyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Arrays;

@RestController
@RequestMapping("/api/properties")
public class PropertyController {

    @Autowired
    private PropertyService propertyService;

    @PostMapping("/create")
    public ResponseEntity<?> createListing(
            @RequestParam("flatType") String flatType,
            @RequestParam("location") String location,
            @RequestParam("amenities") String amenities,
            @RequestParam("rent") Float rent,
            @RequestParam("cityid") Long cityid, // ✅ Matches frontend
            @RequestParam("capacity") Integer capacity,
            @RequestParam("images") MultipartFile[] images
    ) {
        try {
            PropertyRequest request = new PropertyRequest();
            request.setFlatType(flatType);
            request.setLocation(location);
            request.setAmenities(amenities);
            request.setRent(rent);
            request.setCityid(cityid != null ? cityid.intValue() : null); // ✅ Convert Long -> Integer
            request.setCapacity(capacity);
            request.setImages(Arrays.asList(images));

            Property saved = propertyService.createProperty(request);
            return ResponseEntity.ok(saved);
        } catch (Exception e) {
            e.printStackTrace(); // helpful for debugging
            return ResponseEntity.badRequest().body("Failed to create property: " + e.getMessage());
        }
    }
}
