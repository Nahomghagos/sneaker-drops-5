package com.pluralsight.sneakerdrops5.repository;

import com.pluralsight.sneakerdrops5.model.Brand;
import org.springframework.data.jpa.repository.JpaRepository;

// Reads and writes the brands table. Only an interface, like SneakerRepository:
// Spring writes the class behind it when the app starts.
public interface BrandRepository extends JpaRepository<Brand, Integer> {
}