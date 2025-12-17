package com.ecommerce.tests;

import com.ecommerce.base.BaseTest;
import com.ecommerce.pages.*;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.time.Duration;

/**
 * Tests pour le processus de paiement complet
 */
public class CheckoutTest extends BaseTest {

    private ProductsPage productsPage;
    private WebDriverWait wait;

    /**
     * Se connecter et ajouter des produits avant chaque test
     */
    @BeforeMethod
    public void loginAndAddProductsBeforeTest() {
        LoginPage loginPage = new LoginPage(driver);
        productsPage = loginPage.login("standard_user", "secret_sauce");
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        waitFor(1000);

        // Ajouter un produit au panier
        productsPage.addProductToCartByIndex(0);

        // Attendre que le badge du panier apparaisse (il n'existe pas quand le panier est vide)
        wait.until(ExpectedConditions.presenceOfElementLocated(By.className("shopping_cart_badge")));
        // Ensuite attendre qu'il affiche "1"
        wait.until(ExpectedConditions.textToBe(By.className("shopping_cart_badge"), "1"));
        System.out.println("✓ Produit #1 ajouté au panier");
        waitFor(300);
    }

    /**
     * Test du processus de checkout complet
     */
    @Test(priority = 1, description = "Processus de checkout complet")
    public void testCompleteCheckoutProcess() {
        System.out.println("\n========================================");
        System.out.println("TEST: Processus de checkout complet");
        System.out.println("========================================");

        // 1. Aller au panier
        CartPage cartPage = productsPage.goToCart();

        // Attendre que la page du panier se charge complètement
        wait.until(ExpectedConditions.urlContains("/cart.html"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("title")));
        wait.until(ExpectedConditions.elementToBeClickable(By.id("checkout")));
        waitFor(500);
        System.out.println("✓ Navigation vers le panier");

        Assert.assertTrue(cartPage.isCartPageDisplayed(),
                "La page du panier devrait être affichée");
        System.out.println("✓ Page du panier affichée");

        // 2. Commencer le checkout
        CheckoutStepOnePage checkoutStep1 = cartPage.proceedToCheckout();

        // Attendre que la page de checkout step 1 se charge
        wait.until(ExpectedConditions.urlContains("/checkout-step-one.html"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("first-name")));
        waitFor(500);

        Assert.assertTrue(checkoutStep1.isCheckoutStepOnePageDisplayed(),
                "La page de checkout step 1 devrait être affichée");
        System.out.println("✓ Page checkout step 1 affichée");

        // 3. Remplir les informations
        CheckoutStepTwoPage checkoutStep2 = checkoutStep1.completeCheckoutStepOne(
                "John", "Doe", "75001"
        );

        // Attendre que la page de checkout step 2 se charge
        wait.until(ExpectedConditions.urlContains("/checkout-step-two.html"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("summary_info")));
        waitFor(500);

        Assert.assertTrue(checkoutStep2.isCheckoutStepTwoPageDisplayed(),
                "La page de checkout step 2 devrait être affichée");
        System.out.println("✓ Page checkout step 2 affichée");

        // 4. Vérifier les informations du récapitulatif
        int itemCount = checkoutStep2.getItemCount();
        Assert.assertTrue(itemCount > 0,
                "Le récapitulatif devrait contenir au moins 1 article");
        System.out.println("✓ Articles dans le récapitulatif: " + itemCount);

        // Afficher les montants
        String subtotal = checkoutStep2.getSubtotal();
        String tax = checkoutStep2.getTax();
        String total = checkoutStep2.getTotal();
        System.out.println("  Sous-total: " + subtotal);
        System.out.println("  Taxe: " + tax);
        System.out.println("  Total: " + total);

        // 5. Finaliser la commande
        CheckoutCompletePage completePage = checkoutStep2.clickFinish();

        // Attendre que la page de confirmation se charge
        wait.until(ExpectedConditions.urlContains("/checkout-complete.html"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("complete-header")));
        waitFor(500);

        Assert.assertTrue(completePage.isCheckoutCompletePageDisplayed(),
                "La page de confirmation devrait être affichée");
        System.out.println("✓ Page de confirmation affichée");

        // 6. Vérifier que la commande est complète
        Assert.assertTrue(completePage.isOrderComplete(),
                "La commande devrait être marquée comme complète");
        System.out.println("✓ Commande complétée avec succès");

        String confirmationHeader = completePage.getConfirmationHeader();
        System.out.println("  Message de confirmation: " + confirmationHeader);

        System.out.println("========================================");
        System.out.println("✓ TEST RÉUSSI");
        System.out.println("========================================\n");
    }

    /**
     * Test de validation des champs obligatoires au checkout
     */
    @Test(priority = 2, description = "Validation des champs obligatoires au checkout")
    public void testCheckoutFieldValidation() {
        System.out.println("\n========================================");
        System.out.println("TEST: Validation des champs obligatoires");
        System.out.println("========================================");

        // Aller au panier et commencer le checkout
        CartPage cartPage = productsPage.goToCart();

        // Attendre que la page du panier se charge
        wait.until(ExpectedConditions.urlContains("/cart.html"));
        wait.until(ExpectedConditions.elementToBeClickable(By.id("checkout")));
        waitFor(500);
        System.out.println("✓ Navigation vers le panier");

        CheckoutStepOnePage checkoutStep1 = cartPage.proceedToCheckout();

        // Attendre la page de checkout step 1
        wait.until(ExpectedConditions.urlContains("/checkout-step-one.html"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("continue")));
        waitFor(500);
        System.out.println("✓ Début du processus de checkout");

        // Essayer de continuer sans remplir les champs
        checkoutStep1.clickContinue();

        // Attendre que le message d'erreur apparaisse
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("[data-test='error']")
        ));
        waitFor(300);
        System.out.println("✓ Passage à l'étape suivante du checkout");

        // Vérifier qu'un message d'erreur est affiché
        String errorMessage = checkoutStep1.getErrorMessage();
        Assert.assertFalse(errorMessage.isEmpty(),
                "Un message d'erreur devrait être affiché pour les champs vides");
        System.out.println("✓ Message d'erreur affiché: " + errorMessage);

        // Vérifier que nous sommes toujours sur la même page
        Assert.assertTrue(checkoutStep1.isCheckoutStepOnePageDisplayed(),
                "L'utilisateur devrait rester sur la page checkout step 1");
        System.out.println("✓ Validation des champs fonctionne correctement");

        System.out.println("========================================");
        System.out.println("✓ TEST RÉUSSI");
        System.out.println("========================================\n");
    }

    /**
     * Test d'annulation du checkout
     */
    @Test(priority = 3, description = "Annulation du processus de checkout")
    public void testCheckoutCancellation() {
        System.out.println("\n========================================");
        System.out.println("TEST: Annulation du checkout");
        System.out.println("========================================");

        // Aller au panier et commencer le checkout
        CartPage cartPage = productsPage.goToCart();

        // Attendre la page du panier
        wait.until(ExpectedConditions.urlContains("/cart.html"));
        wait.until(ExpectedConditions.elementToBeClickable(By.id("checkout")));
        waitFor(500);
        System.out.println("✓ Navigation vers le panier");

        CheckoutStepOnePage checkoutStep1 = cartPage.proceedToCheckout();

        // Attendre la page de checkout step 1
        wait.until(ExpectedConditions.urlContains("/checkout-step-one.html"));
        wait.until(ExpectedConditions.elementToBeClickable(By.id("cancel")));
        waitFor(500);
        System.out.println("✓ Début du processus de checkout");

        // Annuler le checkout
        CartPage returnedCartPage = checkoutStep1.clickCancel();

        // Attendre le retour à la page du panier
        wait.until(ExpectedConditions.urlContains("/cart.html"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("title")));
        waitFor(500);
        System.out.println("✓ Annulation du checkout");

        // Vérifier que nous sommes revenus au panier
        Assert.assertTrue(returnedCartPage.isCartPageDisplayed(),
                "La page du panier devrait être affichée après annulation");
        System.out.println("✓ Retour au panier réussi");

        // Vérifier que le panier contient toujours l'article
        Assert.assertFalse(returnedCartPage.isCartEmpty(),
                "Le panier ne devrait pas être vide");
        System.out.println("✓ Articles toujours dans le panier");

        System.out.println("========================================");
        System.out.println("✓ TEST RÉUSSI");
        System.out.println("========================================\n");
    }

    /**
     * Test avec plusieurs produits
     */
    @Test(priority = 4, description = "Checkout avec plusieurs produits")
    public void testCheckoutWithMultipleProducts() {
        System.out.println("\n========================================");
        System.out.println("TEST: Checkout avec plusieurs produits");
        System.out.println("========================================");

        // Ajouter un deuxième produit
        productsPage.addProductToCartByIndex(1);

        // Attendre que le compteur se mette à jour
        wait.until(ExpectedConditions.textToBe(By.className("shopping_cart_badge"), "2"));
        System.out.println("✓ Produit #2 ajouté au panier");
        waitFor(300);

        // Vérifier le compteur du panier
        int cartCount = productsPage.getCartItemCount();
        Assert.assertEquals(cartCount, 2,
                "Le panier devrait contenir 2 articles");
        System.out.println("✓ 2 articles dans le panier");

        // Processus de checkout complet
        CartPage cartPage = productsPage.goToCart();

        // Attendre la page du panier
        wait.until(ExpectedConditions.urlContains("/cart.html"));
        wait.until(ExpectedConditions.numberOfElementsToBe(By.className("cart_item"), 2));
        waitFor(500);
        System.out.println("✓ Navigation vers le panier");

        CheckoutStepOnePage checkoutStep1 = cartPage.proceedToCheckout();

        // Attendre la page de checkout step 1
        wait.until(ExpectedConditions.urlContains("/checkout-step-one.html"));
        waitFor(500);
        System.out.println("✓ Début du processus de checkout");

        CheckoutStepTwoPage checkoutStep2 = checkoutStep1.completeCheckoutStepOne(
                "Jane", "Smith", "69001"
        );

        // Attendre la page de checkout step 2
        wait.until(ExpectedConditions.urlContains("/checkout-step-two.html"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("summary_info")));
        waitFor(500);
        System.out.println("✓ Prénom saisi: Jane");
        System.out.println("✓ Nom saisi: Smith");
        System.out.println("✓ Code postal saisi: 69001");
        System.out.println("✓ Formulaire de checkout rempli");
        System.out.println("✓ Passage à l'étape suivante du checkout");

        // Vérifier que les 2 produits sont dans le récapitulatif
        int itemCount = checkoutStep2.getItemCount();
        Assert.assertEquals(itemCount, 2,
                "Le récapitulatif devrait contenir 2 articles");
        System.out.println("✓ 2 articles dans le récapitulatif");

        // Afficher les détails des produits
        for (int i = 0; i < itemCount; i++) {
            String productName = checkoutStep2.getProductName(i);
            String productPrice = checkoutStep2.getProductPrice(i);
            System.out.println("  Produit " + (i+1) + ": " + productName + " - " + productPrice);
        }

        // Finaliser
        CheckoutCompletePage completePage = checkoutStep2.clickFinish();

        // Attendre la page de confirmation
        wait.until(ExpectedConditions.urlContains("/checkout-complete.html"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("complete-header")));
        waitFor(500);
        System.out.println("✓ Commande finalisée");

        Assert.assertTrue(completePage.isOrderComplete(),
                "La commande devrait être complète");
        System.out.println("✓ Commande de 2 produits complétée");

        System.out.println("========================================");
        System.out.println("✓ TEST RÉUSSI");
        System.out.println("========================================\n");
    }
}