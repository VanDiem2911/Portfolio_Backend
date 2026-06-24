package com.portfolio.backend.controller;

import com.portfolio.backend.model.Property;
import com.portfolio.backend.repository.PropertyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/properties")
public class PropertyController {

    @Autowired
    private PropertyRepository propertyRepository;

    @GetMapping
    public List<Property> getAllProperties(@RequestParam(required = false) String type) {
        if (type != null && !type.isEmpty() && !"all".equalsIgnoreCase(type)) {
            return propertyRepository.findByType(type);
        }
        return propertyRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Property> getPropertyById(@PathVariable String id) {
        Optional<Property> property = propertyRepository.findById(id);
        return property.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Property> createProperty(@RequestBody Property property) {
        property.setCreatedAt(LocalDateTime.now());
        normalizePropertyImages(property);
        if (property.getStatus() == null || property.getStatus().isEmpty()) {
            property.setStatus("available");
        }
        Property savedProperty = propertyRepository.save(property);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedProperty);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Property> updateProperty(@PathVariable String id, @RequestBody Property propertyDetails) {
        Optional<Property> optionalProperty = propertyRepository.findById(id);
        if (optionalProperty.isPresent()) {
            Property property = optionalProperty.get();
            property.setTitle(propertyDetails.getTitle());
            property.setDescription(propertyDetails.getDescription());
            property.setPrice(propertyDetails.getPrice());
            property.setLocation(propertyDetails.getLocation());
            property.setMapLocation(propertyDetails.getMapLocation());
            property.setArea(propertyDetails.getArea());
            property.setType(propertyDetails.getType());
            property.setImageUrl(propertyDetails.getImageUrl());
            property.setImageUrls(propertyDetails.getImageUrls());
            normalizePropertyImages(property);
            property.setContactPhone(propertyDetails.getContactPhone());
            property.setContactName(propertyDetails.getContactName());
            property.setStatus(propertyDetails.getStatus());
            
            Property updatedProperty = propertyRepository.save(property);
            return ResponseEntity.ok(updatedProperty);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    private void normalizePropertyImages(Property property) {
        if (property.getImageUrls() == null || property.getImageUrls().isEmpty()) {
            if (property.getImageUrl() != null && !property.getImageUrl().isBlank()) {
                property.setImageUrls(List.of(property.getImageUrl()));
            }
            return;
        }

        if (property.getImageUrl() == null || property.getImageUrl().isBlank()) {
            property.setImageUrl(property.getImageUrls().get(0));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteProperty(@PathVariable String id) {
        Optional<Property> property = propertyRepository.findById(id);
        if (property.isPresent()) {
            propertyRepository.deleteById(id);
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
