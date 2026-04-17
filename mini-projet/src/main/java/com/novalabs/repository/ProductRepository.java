package com.novalabs.repository;

import com.novalabs.model.Product;

import java.util.List;

// Contrat
public interface ProductRepository {
    // Create
    Product saveProduct(Product product);

    // Read
    Product getProductById(Long id);

    List<Product> getAllProducts();

    // Update
    Product updateProduct(Long id, Product product);

    // Delete
    boolean deleteProduct(Long id);

    Product getProductByLibelleAndPrice(String libelle, float price);
}
