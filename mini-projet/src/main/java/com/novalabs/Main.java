package com.novalabs;

import com.novalabs.repository.ProductRepositoryImpl;
import com.novalabs.service.ProductServiceImpl;
import com.novalabs.view.console.ProductView;

import java.util.Scanner;

public class Main {
    private final static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        // Instanciation de la Vue
        ProductView productView = new ProductView(scanner);
        ProductServiceImpl productService = new ProductServiceImpl();
        ProductRepositoryImpl productRepository = new ProductRepositoryImpl();

        int choice;
        while (true) {
            System.out.println("Bienvenue dans l'application de gestion de produits");
            System.out.println("1. Créer un produit");
            System.out.println("2. Afficher tous les produits");
            System.out.println("3. Modifier un produit");
            System.out.println("4. Supprimer un produit");
            System.out.println("5. Quitter");
            choice = scanner.nextInt();
            if (choice < 1 || choice > 5) {
                System.out.println("Choix invalide. Veuillez entrer un choix entre 1 et 5.");
            }
            scanner.nextLine(); // Récupération du \n
            switch (choice) {
                case 1:
                    // créer un produit
                    productView.createProduct();
                    break;
                case 2:
                    // afficher tous les produits
                    productView.displayAllProducts();
                    break;
                case 3:
                    // modifier un produit
                    break;
                case 4:
                    // supprimer un produit
                    break;
                case 5:
                    System.out.println("Au revoir!");
                    System.exit(0);
                    // Fermer le scanner
                    scanner.close();
            }
        }


    }
}

// CRUD: Create Update Read Delete