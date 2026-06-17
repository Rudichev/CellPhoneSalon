package com.CellPhoneSalon.data.repositories;

import com.CellPhoneSalon.data.DataStore;
import com.CellPhoneSalon.data.interfaces.IProductRepository;
import com.CellPhoneSalon.model.Product;
import java.util.*;
import java.util.stream.Collectors;

public class ProductRepository implements IProductRepository {
    private DataStore dataStore = DataStore.getInstance();

    @Override
    public Product findById(int id) {
        return dataStore.getProducts().get(id);
    }

    @Override
    public List<Product> findAll() {
        return new ArrayList<>(dataStore.getProducts().values());
    }

    @Override
    public List<Product> findByCategory(String category) {
        return dataStore.getProducts().values().stream()
                .filter(p -> p.getCategory().equals(category))
                .collect(Collectors.toList());
    }

    @Override
    public List<Product> searchByName(String query) {
        return dataStore.getProducts().values().stream()
                .filter(p -> p.getName().toLowerCase().contains(query.toLowerCase()))
                .collect(Collectors.toList());
    }

    @Override
    public Product save(Product product) {
        if (product.getId() == 0) {
            product.setId(dataStore.getProducts().size() + 1);
        }
        dataStore.getProducts().put(product.getId(), product);
        return product;
    }
}
