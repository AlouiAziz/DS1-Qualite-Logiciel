package com.ecommerce.tests;

import com.ecommerce.base.BaseTest;
import com.ecommerce.pages.LoginPage;
import com.ecommerce.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Tests pour la fonctionnalité de connexion
 */
public class LoginTest extends BaseTest {

    /**
     * Test de connexion avec des identifiants valides
     */
    @Test(priority = 1, description = "Connexion avec des identifiants valides")
    public void testLoginWithValidCredentials() {
        System.out.println("\n========================================");
        System.out.println("TEST: Connexion avec identifiants valides");
        System.out.println("========================================");

        // Créer une instance de LoginPage
        LoginPage loginPage = new LoginPage(driver);

        // Vérifier que la page de connexion est affichée
        Assert.assertTrue(loginPage.isLoginPageDisplayed(),
                "La page de connexion devrait être affichée");
        System.out.println("✓ Page de connexion affichée");

        // Effectuer la connexion
        ProductsPage productsPage = loginPage.login("standard_user", "secret_sauce");

        // Attendre un peu pour voir le résultat
        waitFor(2000);

        // Vérifier que la connexion a réussi et que la page des produits est affichée
        Assert.assertTrue(productsPage.isProductsPageDisplayed(),
                "La page des produits devrait être affichée après connexion");
        System.out.println("✓ Connexion réussie - Page des produits affichée");

        // Vérifier le titre de la page
        String pageTitle = productsPage.getPageTitleText();
        Assert.assertEquals(pageTitle, "Products",
                "Le titre de la page devrait être 'Products'");
        System.out.println("✓ Titre de la page vérifié: " + pageTitle);

        System.out.println("========================================");
        System.out.println("✓ TEST RÉUSSI");
        System.out.println("========================================\n");
    }

    /**
     * Test de connexion avec un mot de passe invalide
     */
    @Test(priority = 2, description = "Connexion avec un mot de passe invalide")
    public void testLoginWithInvalidPassword() {
        System.out.println("\n========================================");
        System.out.println("TEST: Connexion avec mot de passe invalide");
        System.out.println("========================================");

        LoginPage loginPage = new LoginPage(driver);

        // Tenter de se connecter avec un mot de passe incorrect
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("wrong_password");
        loginPage.clickLoginButton();

        waitFor(1000);

        // Vérifier qu'un message d'erreur est affiché
        String errorMessage = loginPage.getErrorMessage();
        Assert.assertFalse(errorMessage.isEmpty(),
                "Un message d'erreur devrait être affiché");
        System.out.println("✓ Message d'erreur affiché: " + errorMessage);

        // Vérifier que l'utilisateur est toujours sur la page de connexion
        Assert.assertTrue(loginPage.isLoginPageDisplayed(),
                "L'utilisateur devrait rester sur la page de connexion");
        System.out.println("✓ Utilisateur toujours sur la page de connexion");

        System.out.println("========================================");
        System.out.println("✓ TEST RÉUSSI");
        System.out.println("========================================\n");
    }

    /**
     * Test de connexion avec un nom d'utilisateur invalide
     */
    @Test(priority = 3, description = "Connexion avec un nom d'utilisateur invalide")
    public void testLoginWithInvalidUsername() {
        System.out.println("\n========================================");
        System.out.println("TEST: Connexion avec nom d'utilisateur invalide");
        System.out.println("========================================");

        LoginPage loginPage = new LoginPage(driver);

        // Tenter de se connecter avec un nom d'utilisateur incorrect
        loginPage.enterUsername("invalid_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLoginButton();

        waitFor(1000);

        // Vérifier qu'un message d'erreur est affiché
        String errorMessage = loginPage.getErrorMessage();
        Assert.assertFalse(errorMessage.isEmpty(),
                "Un message d'erreur devrait être affiché");
        System.out.println("✓ Message d'erreur affiché: " + errorMessage);

        System.out.println("========================================");
        System.out.println("✓ TEST RÉUSSI");
        System.out.println("========================================\n");
    }

    /**
     * Test de connexion avec des champs vides
     */
    @Test(priority = 4, description = "Connexion avec des champs vides")
    public void testLoginWithEmptyFields() {
        System.out.println("\n========================================");
        System.out.println("TEST: Connexion avec champs vides");
        System.out.println("========================================");

        LoginPage loginPage = new LoginPage(driver);

        // Cliquer sur le bouton de connexion sans remplir les champs
        loginPage.clickLoginButton();

        waitFor(1000);

        // Vérifier qu'un message d'erreur est affiché
        String errorMessage = loginPage.getErrorMessage();
        Assert.assertFalse(errorMessage.isEmpty(),
                "Un message d'erreur devrait être affiché pour les champs vides");
        System.out.println("✓ Message d'erreur affiché: " + errorMessage);

        System.out.println("========================================");
        System.out.println("✓ TEST RÉUSSI");
        System.out.println("========================================\n");
    }
}