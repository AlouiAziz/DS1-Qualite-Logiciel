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
 * Page Object pour la page des produits
 */
public class ProductsPage extends BasePage {

    private WebDriverWait wait;

    // Localisateurs des éléments
    @FindBy(className = "title")
    private WebElement pageTitle;

    @FindBy(className = "shopping_cart_link")
    private WebElement cartIcon;

    @FindBy(className = "shopping_cart_badge")
    private WebElement cartBadge;

    @FindBy(className = "inventory_item")
    private List<WebElement> productItems;

    @FindBy(css = ".product_sort_container")
    private WebElement sortDropdown;

    @FindBy(id = "react-burger-menu-btn")
    private WebElement menuButton;

    /**
     * Constructeur
     * @param driver Instance du WebDriver
     */
    public ProductsPage(WebDriver driver) {
        super(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Vérifie si la page des produits est affichée
     * @return true si la page est affichée
     */
    public boolean isProductsPageDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOf(pageTitle));
            return isDisplayed(pageTitle) && getText(pageTitle).equals("Products");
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
     * Récupère le nombre de produits affichés
     * @return Nombre de produits
     */
    public int getProductCount() {
        wait.until(ExpectedConditions.visibilityOfAllElements(productItems));
        return productItems.size();
    }

    /**
     * Ajoute un produit au panier par son nom
     * @param productName Nom du produit
     */
    public void addProductToCart(String productName) {
        try {
            // Construire le localisateur dynamique pour le bouton "Add to cart"
            String buttonId = "add-to-cart-" + productName.toLowerCase().replace(" ", "-");
            By addToCartButton = By.id(buttonId);

            // Attendre que le bouton soit cliquable
            WebElement button = wait.until(ExpectedConditions.elementToBeClickable(addToCartButton));
            button.click();

            System.out.println("✓ Produit ajouté au panier: " + productName);

            // Petite pause pour que l'ajout soit effectif
            Thread.sleep(500);
        } catch (Exception e) {
            System.out.println("❌ Erreur lors de l'ajout du produit: " + e.getMessage());
        }
    }

    /**
     * Ajoute un produit au panier par son index
     * @param index Index du produit (0-based)
     */
    public void addProductToCartByIndex(int index) {
        try {
            // Attendre que tous les produits soient visibles
            wait.until(ExpectedConditions.visibilityOfAllElements(productItems));

            if (index < productItems.size()) {
                WebElement product = productItems.get(index);

                // Trouver le bouton "Add to cart" dans ce produit
                WebElement addButton = product.findElement(By.cssSelector("button[id^='add-to-cart']"));

                // Attendre que le bouton soit cliquable
                wait.until(ExpectedConditions.elementToBeClickable(addButton));

                // Cliquer sur le bouton
                addButton.click();

                System.out.println("✓ Produit #" + (index + 1) + " ajouté au panier");

                // Attendre que l'ajout soit effectif (le bouton change de "Add to cart" à "Remove")
                Thread.sleep(800);
            } else {
                System.out.println("❌ Index invalide: " + index);
            }
        } catch (Exception e) {
            System.out.println("❌ Erreur lors de l'ajout du produit #" + (index + 1) + ": " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Récupère le nombre d'articles dans le panier
     * @return Nombre d'articles (0 si le badge n'est pas affiché)
     */
    public int getCartItemCount() {
        try {
            // Attendre un court instant pour que le badge se mette à jour
            Thread.sleep(300);

            // Vérifier si le badge existe et est affiché
            List<WebElement> badges = driver.findElements(By.className("shopping_cart_badge"));
            if (!badges.isEmpty() && badges.get(0).isDisplayed()) {
                String badgeText = badges.get(0).getText();
                return Integer.parseInt(badgeText);
            }
        } catch (Exception e) {
            // Si le badge n'existe pas ou est vide, retourner 0
            return 0;
        }
        return 0;
    }

    /**
     * Clique sur l'icône du panier pour accéder au panier
     * @return Instance de CartPage
     */
    public CartPage goToCart() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(cartIcon));
            click(cartIcon);

            // Attendre que la page du panier se charge
            wait.until(ExpectedConditions.urlContains("/cart.html"));

            System.out.println("✓ Navigation vers le panier");
        } catch (Exception e) {
            System.out.println("❌ Erreur lors de la navigation vers le panier: " + e.getMessage());
        }
        return new CartPage(driver);
    }

    /**
     * Récupère le nom d'un produit par son index
     * @param index Index du produit
     * @return Nom du produit
     */
    public String getProductName(int index) {
        try {
            wait.until(ExpectedConditions.visibilityOfAllElements(productItems));

            if (index < productItems.size()) {
                WebElement product = productItems.get(index);
                WebElement nameElement = product.findElement(By.className("inventory_item_name"));
                return nameElement.getText();
            }
        } catch (Exception e) {
            System.out.println("❌ Erreur lors de la récupération du nom du produit: " + e.getMessage());
        }
        return "";
    }

    /**
     * Récupère le prix d'un produit par son index
     * @param index Index du produit
     * @return Prix du produit
     */
    public String getProductPrice(int index) {
        try {
            wait.until(ExpectedConditions.visibilityOfAllElements(productItems));

            if (index < productItems.size()) {
                WebElement product = productItems.get(index);
                WebElement priceElement = product.findElement(By.className("inventory_item_price"));
                return priceElement.getText();
            }
        } catch (Exception e) {
            System.out.println("❌ Erreur lors de la récupération du prix du produit: " + e.getMessage());
        }
        return "";
    }

    /**
     * Vérifie si un produit spécifique est affiché
     * @param productName Nom du produit
     * @return true si le produit est affiché
     */
    public boolean isProductDisplayed(String productName) {
        try {
            wait.until(ExpectedConditions.visibilityOfAllElements(productItems));

            for (WebElement product : productItems) {
                WebElement nameElement = product.findElement(By.className("inventory_item_name"));
                String name = nameElement.getText();
                if (name.equals(productName)) {
                    return true;
                }
            }
        } catch (Exception e) {
            System.out.println("❌ Erreur lors de la recherche du produit: " + e.getMessage());
        }
        return false;
    }
}