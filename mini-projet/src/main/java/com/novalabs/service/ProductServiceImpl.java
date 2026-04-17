package com.novalabs.service;

import com.novalabs.model.Product;
import com.novalabs.repository.ProductRepository;
import com.novalabs.repository.ProductRepositoryImpl;

import java.util.List;

public class ProductServiceImpl implements ProductService {

    // L'instanciation de la classe ProductRepositoryImpl
    private final ProductRepositoryImpl productRepository = new ProductRepositoryImpl();

    @Override
    public Product saveProduct(Product product) {
        return productRepository.saveProduct(product);
    }

    @Override
    public Product getProductById(Long id) {
        return productRepository.getProductById(id);
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.getAllProducts();
    }

    @Override
    public boolean deleteProduct(Long id) {
        return productRepository.deleteProduct(id);
    }

    @Override
    public Product updateProduct(Long id, Product product) {
        return productRepository.updateProduct(id, product);
    }

    @Override
    public Product getProductByLibelleAndPrice(String libelle, float price) {
        return productRepository.getProductByLibelleAndPrice(libelle, price);
    }
}
