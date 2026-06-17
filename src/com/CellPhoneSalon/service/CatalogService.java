package com.CellPhoneSalon.service;

import com.CellPhoneSalon.data.repositories.ProductRepository;
import com.CellPhoneSalon.model.Product;
import java.util.List;

public class CatalogService {
    private ProductRepository productRepository = new ProductRepository();

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public List<Product> getProductsByCategory(String category) {
        return productRepository.findByCategory(category);
    }

    public List<Product> searchProducts(String query) {
        return productRepository.searchByName(query);
    }

    public Product getProductById(int id) {
        return productRepository.findById(id);
    }
}
