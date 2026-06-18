package com.CellPhoneSalon.controller;

import com.CellPhoneSalon.model.Product;
import com.CellPhoneSalon.service.CatalogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/catalog")
@CrossOrigin(origins = "*")
public class CatalogController {

    @Autowired
    private CatalogService catalogService;

    @GetMapping("/products")
    public List<Product> getAllProducts() {
        return catalogService.getAllProducts();
    }

    @GetMapping("/products/search")
    public List<Product> searchProducts(@RequestParam String query) {
        return catalogService.searchProducts(query);
    }

    @GetMapping("/products/category/{category}")
    public List<Product> getProductsByCategory(@PathVariable String category) {
        return catalogService.getProductsByCategory(category);
    }
}