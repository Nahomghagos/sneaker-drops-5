package com.pluralsight.sneakerdrops5.controller;

import com.pluralsight.sneakerdrops5.model.Catalog;
import com.pluralsight.sneakerdrops5.service.CatalogService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// Receives GET /catalog: every sneaker and every brand in one answer.
@RestController
@RequestMapping("/catalog")
public class CatalogController {

    private final CatalogService catalogService;

    public CatalogController(CatalogService catalogService) {
        this.catalogService = catalogService;
    }

    @GetMapping
    public Catalog getCatalog() {
        return catalogService.getCatalog();
    }
}