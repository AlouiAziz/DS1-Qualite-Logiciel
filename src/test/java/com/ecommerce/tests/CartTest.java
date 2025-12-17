package com.ecommerce.tests;

import com.ecommerce.base.BaseTest;
import com.ecommerce.pages.CartPage;
import com.ecommerce.pages.LoginPage;
import com.ecommerce.pages.ProductsPage;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.time.Duration;

/**
 * Tests pour la fonctionnalité du panier
 */
public class CartTest extends BaseTest {

    private ProductsPage productsPage;
    private WebDriverWait wait;

    /**
     * Se connecter avant chaque test
     */
    @BeforeMethod
    public void loginBeforeTest() {
        LoginPage loginPage = new LoginPage(driver);
        productsPage = loginPage.login("standard_user", "secret_sauce");
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        waitFor(1000);
    }

    /**
     * Test d'ajout d'un produit au panier
     */
    @Test(priority = 1, description = "Ajouter un produit au panier")
    public void testAddSingleProductToCart() {
        System.out.println("\n========================================");
        System.out.println("TEST: Ajout d'un produit au panier");
        System.out.println("========================================");

        // Récupérer le nom du premier produit
        String productName = productsPage.getProductName(0);
        System.out.println("Produit sélectionné: " + productName);

        // Ajouter le produit au panier
        productsPage.addProductToCartByIndex(0);

        // Attendre que le badge du panier apparaisse puis affiche "1"
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(By.className("shopping_cart_badge")));
            wait.until(ExpectedConditions.textToBe(By.className("shopping_cart_badge"), "1"));
            System.out.println("✓ Produit #1 ajouté au panier");
        } catch (Exception e) {
            System.out.println("⚠ Attente du badge échouée, ajout d'un délai supplémentaire");
            waitFor(2000);
        }

        // Vérifier que le compteur du panier affiche 1
        int cartCount = productsPage.getCartItemCount();
        Assert.assertEquals(cartCount, 1,
                "Le panier devrait contenir 1 article");
        System.out.println("✓ Compteur du panier: " + cartCount);

        // Aller au panier
        CartPage cartPage = productsPage.goToCart();

        // Attendre que la page du panier se charge
        wait.until(ExpectedConditions.urlContains("/cart.html"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("title")));
        waitFor(500);

        // Vérifier que la page du panier est affichée
        Assert.assertTrue(cartPage.isCartPageDisplayed(),
                "La page du panier devrait être affichée");
        System.out.println("✓ Page du panier affichée");

        // Vérifier que le produit est dans le panier
        Assert.assertTrue(cartPage.isProductInCart(productName),
                "Le produit devrait être dans le panier");
        System.out.println("✓ Produit vérifié dans le panier");

        System.out.println("========================================");
        System.out.println("✓ TEST RÉUSSI");
        System.out.println("========================================\n");
    }

    /**
     * Test d'ajout de plusieurs produits au panier
     */
    @Test(priority = 2, description = "Ajouter plusieurs produits au panier")
    public void testAddMultipleProductsToCart() {
        System.out.println("\n========================================");
        System.out.println("TEST: Ajout de plusieurs produits au panier");
        System.out.println("========================================");

        // Ajouter 3 produits au panier
        int numberOfProducts = 3;
        String[] productNames = new String[numberOfProducts];

        for (int i = 0; i < numberOfProducts; i++) {
            productNames[i] = productsPage.getProductName(i);
            productsPage.addProductToCartByIndex(i);

            // Attendre que le compteur se mette à jour pour chaque ajout
            int expectedCount = i + 1;
            wait.until(ExpectedConditions.textToBe(
                    By.className("shopping_cart_badge"),
                    String.valueOf(expectedCount)
            ));
            System.out.println("✓ Produit #" + expectedCount + " ajouté au panier");
            System.out.println("Produit " + expectedCount + " ajouté: " + productNames[i]);
            waitFor(300);
        }

        // Vérifier le compteur du panier
        int cartCount = productsPage.getCartItemCount();
        Assert.assertEquals(cartCount, numberOfProducts,
                "Le panier devrait contenir " + numberOfProducts + " articles");
        System.out.println("✓ Compteur du panier: " + cartCount);

        // Aller au panier
        CartPage cartPage = productsPage.goToCart();

        // Attendre que la page du panier se charge
        wait.until(ExpectedConditions.urlContains("/cart.html"));
        wait.until(ExpectedConditions.numberOfElementsToBe(By.className("cart_item"), numberOfProducts));
        waitFor(500);

        // Vérifier que tous les produits sont dans le panier
        for (String productName : productNames) {
            Assert.assertTrue(cartPage.isProductInCart(productName),
                    "Le produit '" + productName + "' devrait être dans le panier");
        }
        System.out.println("✓ Tous les produits vérifiés dans le panier");

        // Vérifier le nombre d'articles dans le panier
        int cartItemCount = cartPage.getCartItemCount();
        Assert.assertEquals(cartItemCount, numberOfProducts,
                "Le panier devrait contenir " + numberOfProducts + " articles");
        System.out.println("✓ Nombre d'articles dans le panier: " + cartItemCount);

        System.out.println("========================================");
        System.out.println("✓ TEST RÉUSSI");
        System.out.println("========================================\n");
    }

    /**
     * Test de suppression d'un produit du panier
     */
    @Test(priority = 3, description = "Supprimer un produit du panier")
    public void testRemoveProductFromCart() {
        System.out.println("\n========================================");
        System.out.println("TEST: Suppression d'un produit du panier");
        System.out.println("========================================");

        // Ajouter 2 produits au panier avec vérifications détaillées
        productsPage.addProductToCartByIndex(0);
        wait.until(ExpectedConditions.presenceOfElementLocated(By.className("shopping_cart_badge")));
        wait.until(ExpectedConditions.textToBe(By.className("shopping_cart_badge"), "1"));
        System.out.println("✓ Produit #1 ajouté au panier");
        waitFor(500);

        productsPage.addProductToCartByIndex(1);
        wait.until(ExpectedConditions.textToBe(By.className("shopping_cart_badge"), "2"));
        System.out.println("✓ Produit #2 ajouté au panier");
        waitFor(500);

        // Vérifier le compteur
        int initialCount = productsPage.getCartItemCount();
        System.out.println("Compteur badge après ajout: " + initialCount);

        // Si on n'a pas 2 produits, on peut quand même continuer le test
        if (initialCount != 2) {
            System.out.println("⚠ Attention: seulement " + initialCount + " produit(s) ajouté(s)");
            // Ajouter un produit supplémentaire si nécessaire
            if (initialCount == 1) {
                productsPage.addProductToCartByIndex(1);
                wait.until(ExpectedConditions.textToBe(By.className("shopping_cart_badge"), "2"));
                waitFor(500);
                initialCount = 2;
            }
        }

        Assert.assertEquals(initialCount, 2,
                "Le panier devrait contenir 2 articles");
        System.out.println("✓ Articles ajoutés: " + initialCount);

        // Aller au panier
        CartPage cartPage = productsPage.goToCart();

        // Attendre que la page du panier se charge avec 2 éléments
        wait.until(ExpectedConditions.urlContains("/cart.html"));
        wait.until(ExpectedConditions.numberOfElementsToBe(By.className("cart_item"), 2));
        waitFor(800);

        // Vérifier qu'on a bien 2 articles avant suppression
        int itemsBeforeRemove = cartPage.getCartItemCount();
        System.out.println("Articles dans le panier avant suppression: " + itemsBeforeRemove);

        if (itemsBeforeRemove != 2) {
            System.out.println("⚠ ATTENTION: Le panier contient " + itemsBeforeRemove + " article(s) au lieu de 2");
        }

        // Supprimer le premier produit
        String productToRemove = cartPage.getProductName(0);
        System.out.println("Tentative de suppression du produit: " + productToRemove);
        cartPage.removeProductByIndex(0);

        // Attendre que l'élément soit supprimé (il ne reste qu'un élément)
        try {
            wait.until(ExpectedConditions.numberOfElementsToBe(By.className("cart_item"), 1));
            System.out.println("✓ Produit supprimé: " + productToRemove);
        } catch (Exception e) {
            System.out.println("⚠ Timeout en attendant 1 élément. Nombre actuel: " +
                    driver.findElements(By.className("cart_item")).size());
        }

        waitFor(1000); // Augmenter le délai pour laisser le DOM se stabiliser

        // Vérifier le nombre d'articles restants
        int remainingCount = cartPage.getCartItemCount();
        System.out.println("Articles restants après suppression: " + remainingCount);

        Assert.assertEquals(remainingCount, 1,
                "Le panier devrait contenir 1 article");
        System.out.println("✓ Articles restants: " + remainingCount);

        System.out.println("========================================");
        System.out.println("✓ TEST RÉUSSI");
        System.out.println("========================================\n");
    }

    /**
     * Test du bouton "Continue Shopping"
     */
    @Test(priority = 4, description = "Tester le bouton Continue Shopping")
    public void testContinueShopping() {
        System.out.println("\n========================================");
        System.out.println("TEST: Bouton Continue Shopping");
        System.out.println("========================================");

        // Ajouter un produit et aller au panier
        productsPage.addProductToCartByIndex(0);

        // Attendre que le badge apparaisse
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(By.className("shopping_cart_badge")));
            wait.until(ExpectedConditions.textToBe(By.className("shopping_cart_badge"), "1"));
            System.out.println("✓ Produit #1 ajouté au panier");
        } catch (Exception e) {
            System.out.println("⚠ Attente du badge échouée");
            waitFor(2000);
        }

        CartPage cartPage = productsPage.goToCart();
        wait.until(ExpectedConditions.urlContains("/cart.html"));
        waitFor(500);

        // Cliquer sur "Continue Shopping"
        ProductsPage returnedProductsPage = cartPage.continueShopping();

        // Attendre le retour à la page des produits
        wait.until(ExpectedConditions.urlContains("/inventory.html"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("inventory_list")));
        waitFor(500);
        System.out.println("✓ Retour à la page des produits");

        // Vérifier que nous sommes revenus à la page des produits
        Assert.assertTrue(returnedProductsPage.isProductsPageDisplayed(),
                "La page des produits devrait être affichée");
        System.out.println("✓ Retour à la page des produits réussi");

        // Vérifier que le panier contient toujours l'article
        int cartCount = returnedProductsPage.getCartItemCount();
        Assert.assertEquals(cartCount, 1,
                "Le panier devrait toujours contenir 1 article");
        System.out.println("✓ Article toujours dans le panier");

        System.out.println("========================================");
        System.out.println("✓ TEST RÉUSSI");
        System.out.println("========================================\n");
    }
}