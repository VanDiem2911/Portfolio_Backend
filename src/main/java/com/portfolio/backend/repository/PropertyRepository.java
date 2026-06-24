package com.portfolio.backend.repository;

import com.portfolio.backend.model.Property;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface PropertyRepository extends MongoRepository<Property, String> {
    List<Property> findByType(String type);
}
