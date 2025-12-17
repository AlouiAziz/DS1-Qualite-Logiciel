package com.ecommerce.pages;

import com.ecommerce.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page Object pour la page du panier
 */
public class CartPage extends BasePage {

    private WebDriverWait wait;

    // Localisateurs des éléments
    @FindBy(className = "title")
    private WebElement pageTitle;

    @FindBy(className = "cart_item")
    private List<WebElement> cartItems;

    @FindBy(id = "checkout")
    private WebElement checkoutButton;

    @FindBy(id = "continue-shopping")
    private WebElement continueShoppingButton;

    @FindBy(className = "inventory_item_name")
    private List<WebElement> productNames;

    @FindBy(className = "inventory_item_price")
    private List<WebElement> productPrices;

    /**
     * Constructeur
     * @param driver Instance du WebDriver
     */
    public CartPage(WebDriver driver) {
        super(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Vérifie si la page du panier est affichée
     * @return true si la page est affichée
     */
    public boolean isCartPageDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOf(pageTitle));
            return isDisplayed(pageTitle) && getText(pageTitle).equals("Your Cart");
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Récupère le titre de la page
     * @return Titre de la page
     */
    public String getPageTitleText() {
        wait.until(ExpectedConditions.visibilityOf(pageTitle));
        return getText(pageTitle);
    }

    /**
     * Récupère le nombre d'articles dans le panier
     * @return Nombre d'articles
     */
    public int getCartItemCount() {
        try {
            // Attendre un délai plus long pour que la liste se mette à jour
            Thread.sleep(800);
            // Rafraîchir la liste des éléments
            cartItems = driver.findElements(By.className("cart_item"));
            return cartItems.size();
        } catch (Exception e) {
            return 0;
        }
    }

    /**
     * Vérifie si le panier est vide
     * @return true si le panier est vide
     */
    public boolean isCartEmpty() {
        try {
            Thread.sleep(300);
            cartItems = driver.findElements(By.className("cart_item"));
            return cartItems.isEmpty();
        } catch (Exception e) {
            return true;
        }
    }

    /**
     * Récupère le nom d'un produit dans le panier
     * @param index Index du produit (0-based)
     * @return Nom du produit
     */
    public String getProductName(int index) {
        try {
            wait.until(ExpectedConditions.visibilityOfAllElements(productNames));
            if (index < productNames.size()) {
                return getText(productNames.get(index));
            }
        } catch (Exception e) {
            System.out.println("Erreur lors de la récupération du nom du produit: " + e.getMessage());
        }
        return "";
    }

    /**
     * Récupère le prix d'un produit dans le panier
     * @param index Index du produit (0-based)
     * @return Prix du produit
     */
    public String getProductPrice(int index) {
        try {
            wait.until(ExpectedConditions.visibilityOfAllElements(productPrices));
            if (index < productPrices.size()) {
                return getText(productPrices.get(index));
            }
        } catch (Exception e) {
            System.out.println("Erreur lors de la récupération du prix du produit: " + e.getMessage());
        }
        return "";
    }

    /**
     * Vérifie si un produit spécifique est dans le panier
     * @param productName Nom du produit
     * @return true si le produit est dans le panier
     */
    public boolean isProductInCart(String productName) {
        try {
            wait.until(ExpectedConditions.visibilityOfAllElements(productNames));
            for (WebElement nameElement : productNames) {
                if (getText(nameElement).equals(productName)) {
                    System.out.println("✓ Produit trouvé dans le panier: " + productName);
                    return true;
                }
            }
        } catch (Exception e) {
            System.out.println("Erreur lors de la recherche du produit: " + e.getMessage());
        }
        System.out.println("✗ Produit non trouvé dans le panier: " + productName);
        return false;
    }

    /**
     * Supprime un produit du panier par son index
     * @param index Index du produit à supprimer
     */
    public void removeProductByIndex(int index) {
        try {
            // Attendre que les éléments soient visibles
            wait.until(ExpectedConditions.visibilityOfAllElements(cartItems));

            if (index < cartItems.size()) {
                WebElement item = cartItems.get(index);
                WebElement removeButton = item.findElement(By.cssSelector("button[id^='remove']"));

                // Attendre que le bouton soit cliquable
                wait.until(ExpectedConditions.elementToBeClickable(removeButton));
                click(removeButton);

                // Attendre que l'élément soit supprimé
                wait.until(ExpectedConditions.numberOfElementsToBeLessThan(
                        By.className("cart_item"),
                        cartItems.size()
                ));

                System.out.println("✓ Produit supprimé du panier");
            }
        } catch (Exception e) {
            System.out.println("Erreur lors de la suppression du produit: " + e.getMessage());
        }
    }

    /**
     * Clique sur le bouton "Continue Shopping"
     * @return Instance de ProductsPage
     */
    public ProductsPage continueShopping() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(continueShoppingButton));
            click(continueShoppingButton);

            // Attendre que la page des produits se charge
            wait.until(ExpectedConditions.urlContains("/inventory.html"));

            System.out.println("✓ Retour à la page des produits");
        } catch (Exception e) {
            System.out.println("Erreur lors du retour à la page des produits: " + e.getMessage());
        }
        return new ProductsPage(driver);
    }

    /**
     * Clique sur le bouton "Checkout" pour commencer le processus de paiement
     * @return Instance de CheckoutStepOnePage
     */
    public CheckoutStepOnePage proceedToCheckout() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(checkoutButton));
            click(checkoutButton);

            // Attendre que la page de checkout se charge
            wait.until(ExpectedConditions.urlContains("/checkout-step-one.html"));

            System.out.println("✓ Début du processus de checkout");
        } catch (Exception e) {
            System.out.println("Erreur lors du début du checkout: " + e.getMessage());
        }
        return new CheckoutStepOnePage(driver);
    }

    /**
     * Récupère tous les noms de produits dans le panier
     * @return Liste des noms de produits
     */
    public String[] getAllProductNames() {
        try {
            wait.until(ExpectedConditions.visibilityOfAllElements(productNames));
            String[] names = new String[productNames.size()];
            for (int i = 0; i < productNames.size(); i++) {
                names[i] = getText(productNames.get(i));
            }
            return names;
        } catch (Exception e) {
            System.out.println("Erreur lors de la récupération des noms de produits: " + e.getMessage());
            return new String[0];
        }
    }
}