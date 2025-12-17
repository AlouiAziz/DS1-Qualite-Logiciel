package com.ecommerce.tests;

import com.ecommerce.base.BaseTest;
import com.ecommerce.pages.LoginPage;
import com.ecommerce.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * Tests pour la fonctionnalité de navigation et de recherche de produits
 */
public class ProductTest extends BaseTest {

    private ProductsPage productsPage;

    /**
     * Se connecter avant chaque test
     */
    @BeforeMethod
    public void loginBeforeTest() {
        LoginPage loginPage = new LoginPage(driver);
        productsPage = loginPage.login("standard_user", "secret_sauce");
        waitFor(1000);
    }

    /**
     * Test pour vérifier l'affichage de la page des produits
     */
    @Test(priority = 1, description = "Vérifier l'affichage de la page des produits")
    public void testProductsPageDisplay() {
        System.out.println("\n========================================");
        System.out.println("TEST: Affichage de la page des produits");
        System.out.println("========================================");

        // Vérifier que la page des produits est affichée
        Assert.assertTrue(productsPage.isProductsPageDisplayed(),
                "La page des produits devrait être affichée");
        System.out.println("✓ Page des produits affichée");

        // Vérifier le titre de la page
        String pageTitle = productsPage.getPageTitleText();
        Assert.assertEquals(pageTitle, "Products",
                "Le titre devrait être 'Products'");
        System.out.println("✓ Titre de la page: " + pageTitle);

        // Vérifier qu'il y a des produits affichés
        int productCount = productsPage.getProductCount();
        Assert.assertTrue(productCount > 0,
                "Des produits devraient être affichés");
        System.out.println("✓ Nombre de produits affichés: " + productCount);

        System.out.println("========================================");
        System.out.println("✓ TEST RÉUSSI");
        System.out.println("========================================\n");
    }

    /**
     * Test pour vérifier l'affichage des détails des produits
     */
    @Test(priority = 2, description = "Vérifier l'affichage des détails des produits")
    public void testProductDetailsDisplay() {
        System.out.println("\n========================================");
        System.out.println("TEST: Affichage des détails des produits");
        System.out.println("========================================");

        // Récupérer les détails du premier produit
        String productName = productsPage.getProductName(0);
        String productPrice = productsPage.getProductPrice(0);

        // Vérifier que le nom n'est pas vide
        Assert.assertFalse(productName.isEmpty(),
                "Le nom du produit ne devrait pas être vide");
        System.out.println("✓ Nom du produit: " + productName);

        // Vérifier que le prix n'est pas vide
        Assert.assertFalse(productPrice.isEmpty(),
                "Le prix du produit ne devrait pas être vide");
        System.out.println("✓ Prix du produit: " + productPrice);

        // Vérifier que le prix contient le symbole $
        Assert.assertTrue(productPrice.contains("$"),
                "Le prix devrait contenir le symbole $");
        System.out.println("✓ Format du prix vérifié");

        System.out.println("========================================");
        System.out.println("✓ TEST RÉUSSI");
        System.out.println("========================================\n");
    }

    /**
     * Test pour vérifier que tous les produits sont affichés
     */
    @Test(priority = 3, description = "Vérifier que tous les produits attendus sont affichés")
    public void testAllProductsAreDisplayed() {
        System.out.println("\n========================================");
        System.out.println("TEST: Tous les produits sont affichés");
        System.out.println("========================================");

        // Produits attendus sur le site de démo
        String[] expectedProducts = {
                "Sauce Labs Backpack",
                "Sauce Labs Bike Light",
                "Sauce Labs Bolt T-Shirt"
        };

        // Vérifier que chaque produit attendu est affiché
        for (String productName : expectedProducts) {
            boolean isDisplayed = productsPage.isProductDisplayed(productName);
            Assert.assertTrue(isDisplayed,
                    "Le produit '" + productName + "' devrait être affiché");
            System.out.println("✓ Produit trouvé: " + productName);
        }

        System.out.println("========================================");
        System.out.println("✓ TEST RÉUSSI");
        System.out.println("========================================\n");
    }

    /**
     * Test pour vérifier la navigation entre les pages
     */
    @Test(priority = 4, description = "Vérifier la navigation sur le site")
    public void testSiteNavigation() {
        System.out.println("\n========================================");
        System.out.println("TEST: Navigation sur le site");
        System.out.println("========================================");

        // Vérifier l'URL actuelle
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("inventory"),
                "L'URL devrait contenir 'inventory'");
        System.out.println("✓ URL vérifiée: " + currentUrl);

        // Vérifier que la page est complètement chargée
        String pageTitle = driver.getTitle();
        Assert.assertNotNull(pageTitle,
                "Le titre de la page ne devrait pas être null");
        System.out.println("✓ Titre de la page: " + pageTitle);

        System.out.println("========================================");
        System.out.println("✓ TEST RÉUSSI");
        System.out.println("========================================\n");
    }
}