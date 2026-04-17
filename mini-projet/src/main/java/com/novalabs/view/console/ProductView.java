package com.novalabs.view.console;

import com.novalabs.model.Product;
import com.novalabs.service.ProductServiceImpl;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class ProductView {
    // Scanner pour saisir
    private final Scanner scanner;

    // Injection de dépendance
    public ProductView(Scanner scanner) {
        this.scanner = scanner;
    }


//    public ProductView() {}

    // Couplage fort
    private final ProductServiceImpl productService = new ProductServiceImpl();

    // Créer un produit
    public void createProduct() {
        System.out.println("Saisir les informations du produit");
        Product product = new Product();
        // Saisie et Vérifie si le produit n'existe pas déjà !
        Map<String, Object> productMap = getValideLibelleAndPrice();
        String libelle = (String) productMap.get("libelle"); // saisir du libelle
        float prix = (float) productMap.get("prix"); // saisir du prix

        product.setLibelle(libelle);
        product.setPrix(prix);
        int quantite;
        // DownCasting / Casting
        // 1.5 -> 1
        quantite = (int) getValideNumber("Quantité");
        product.setQuantite(quantite);

        product = productService.saveProduct(product);
        System.out.println("Produit [ id = " + product.getId() + "] stocké avec succès ");
    }

    private float getValideNumber(String message) {
        float prix;
        do {
            System.out.println(message + " : ");
            prix = scanner.nextFloat();
            scanner.nextLine(); // Récupération du \n
            if (prix <= 0) {
                System.out.println("Valeur invalide");
            }
        } while (prix <= 0);
        return prix;
    }

    private Map<String, Object> getValideLibelleAndPrice() {
        float prix;
        String libelle;
        do {
            System.out.println("Libelle du produit : ");
            libelle = scanner.nextLine();
            prix = getValideNumber("Prix");
            if (libelle.isEmpty()) {
                System.out.println("Libelle invalide");
            }
        } while (libelle.isEmpty());
        Product productFound = productService.getProductByLibelleAndPrice(libelle, prix
        );
        // Récursivité
        if (productFound != null) {
            System.out.println("Produit déjà existant avec le libelle " + productFound.getLibelle() + " et le prix " + productFound.getPrix() + "!");
            return getValideLibelleAndPrice();
        }
        return Map.of("libelle", libelle, "prix", prix);
    }

    // Afficher un produit
    public void displayProduct() {
        System.out.println("Afficher les informations du produit");
    }


    // Afficher tous les produits
    public void displayAllProducts() {
        System.out.println("Afficher tous les produits");
        List<Product> products = productService.getAllProducts();
        for (Product product : products) {
            System.out.println(product);
        }

    }


    // Modifier un produit
    public void updateProduct() {
        System.out.println("Modifier les informations du produit");
    }


    // supprimer un produit
    public void deleteProduct() {
        System.out.println("Supprimer le produit");
    }


}
