package com.novalabs.repository;

import com.novalabs.model.Product;

import java.util.ArrayList;
import java.util.List;

public class ProductRepositoryImpl implements ProductRepository {

    private static Long id = 1L;

    private Long nextId() {
        return id++;
    }


    // id = 1
    // return ++id // incrémente avant de retourner
    // return id++ // retourne avant d'incrémenter
    // Base de données (temporaire)
    private static final List<Product> products = new ArrayList<>();

    @Override
    public Product saveProduct(Product product) {
        // Ajouter l'id au produit
        product.setId(nextId());
        products.add(product); // append(product) (python)
        return product; // à un id

    }

    @Override
    public Product getProductById(Long id) {
        return null;
    }

    @Override
    public List<Product> getAllProducts() {
        return products;
    }

    @Override
    public Product updateProduct(Long id, Product product) {
        return null;
    }

    @Override
    public boolean deleteProduct(Long id) {
        return false;
    }

    @Override
    public Product getProductByLibelleAndPrice(String libelle, float price) {
        Product product = null;
        for (Product p : products) {
            if (p.getLibelle().compareToIgnoreCase(libelle) == 0 && p.getPrix().equals(price)) {
                product = p;
            }
        }
        return product;
    }
}
