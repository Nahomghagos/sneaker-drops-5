package com.pluralsight.sneakerdrops5.service;

import com.pluralsight.sneakerdrops5.model.Catalog;
import org.springframework.stereotype.Service;

// Builds the whole catalog: every sneaker and every brand in one object.
// It needs the two other services. It does not create them with new:
// it asks for them in its constructor and Spring hands over the ones it already made.
@Service
public class CatalogService {

    private final SneakerService sneakerService;
    private final BrandService brandService;

    public CatalogService(SneakerService sneakerService, BrandService brandService) {
        this.sneakerService = sneakerService;
        this.brandService = brandService;
    }

    public Catalog getCatalog() {
        return new Catalog(sneakerService.getAll(), brandService.getAll());
    }
}