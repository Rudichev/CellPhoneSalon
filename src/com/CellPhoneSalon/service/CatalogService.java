package com.CellPhoneSalon.service;

import com.CellPhoneSalon.model.Product;
import com.CellPhoneSalon.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CatalogService {

    @Autowired
    private ProductRepository productRepository;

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
        return productRepository.findById(id).orElse(null);
    }
}