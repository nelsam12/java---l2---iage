package com.novalabs.service;

import com.novalabs.model.Product;

import java.util.List;

public interface ProductService {
    // CRUD
    Product saveProduct(Product product);

    Product getProductById(Long id);

    List<Product> getAllProducts();

    boolean deleteProduct(Long id);

    Product updateProduct(Long id, Product product);

    Product getProductByLibelleAndPrice(String libelle, float price);
}
