package com.flatbuddy.backend.repository;

import com.flatbuddy.backend.entity.Property;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PropertyRepository extends JpaRepository<Property, Long> {
}
