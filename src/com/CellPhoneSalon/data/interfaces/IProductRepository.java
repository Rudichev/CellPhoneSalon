package com.CellPhoneSalon.data.interfaces;

import com.CellPhoneSalon.model.Product;
import java.util.List;

public interface IProductRepository {
    Product findById(int id);
    List<Product> findAll();
    List<Product> findByCategory(String category);
    List<Product> searchByName(String query);
    Product save(Product product);
}
