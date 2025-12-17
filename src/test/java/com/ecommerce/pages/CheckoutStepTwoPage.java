package com.ecommerce.pages;

import com.ecommerce.base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

/**
 * Page Object pour la deuxième étape du checkout (récapitulatif)
 */
public class CheckoutStepTwoPage extends BasePage {

    // Localisateurs des éléments
    @FindBy(className = "title")
    private WebElement pageTitle;

    @FindBy(className = "cart_item")
    private List<WebElement> cartItems;

    @FindBy(className = "inventory_item_name")
    private List<WebElement> productNames;

    @FindBy(className = "inventory_item_price")
    private List<WebElement> productPrices;

    @FindBy(className = "summary_subtotal_label")
    private WebElement subtotalLabel;

    @FindBy(className = "summary_tax_label")
    private WebElement taxLabel;

    @FindBy(className = "summary_total_label")
    private WebElement totalLabel;

    @FindBy(id = "finish")
    private WebElement finishButton;

    @FindBy(id = "cancel")
    private WebElement cancelButton;

    /**
     * Constructeur
     * @param driver Instance du WebDriver
     */
    public CheckoutStepTwoPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Vérifie si la page de checkout step 2 est affichée
     * @return true si la page est affichée
     */
    public boolean isCheckoutStepTwoPageDisplayed() {
        return isDisplayed(pageTitle) && getText(pageTitle).contains("Checkout");
    }

    /**
     * Récupère le titre de la page
     * @return Titre de la page
     */
    public String getPageTitleText() {
        return getText(pageTitle);
    }

    /**
     * Récupère le nombre d'articles dans le récapitulatif
     * @return Nombre d'articles
     */
    public int getItemCount() {
        return cartItems.size();
    }

    /**
     * Récupère le nom d'un produit dans le récapitulatif
     * @param index Index du produit (0-based)
     * @return Nom du produit
     */
    public String getProductName(int index) {
        if (index < productNames.size()) {
            return getText(productNames.get(index));
        }
        return "";
    }

    /**
     * Récupère le prix d'un produit dans le récapitulatif
     * @param index Index du produit (0-based)
     * @return Prix du produit
     */
    public String getProductPrice(int index) {
        if (index < productPrices.size()) {
            return getText(productPrices.get(index));
        }
        return "";
    }

    /**
     * Vérifie si un produit spécifique est dans le récapitulatif
     * @param productName Nom du produit
     * @return true si le produit est présent
     */
    public boolean isProductInSummary(String productName) {
        for (WebElement nameElement : productNames) {
            if (getText(nameElement).equals(productName)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Récupère le sous-total
     * @return Sous-total sous forme de texte
     */
    public String getSubtotal() {
        return getText(subtotalLabel);
    }

    /**
     * Récupère le montant de la taxe
     * @return Taxe sous forme de texte
     */
    public String getTax() {
        return getText(taxLabel);
    }

    /**
     * Récupère le montant total
     * @return Total sous forme de texte
     */
    public String getTotal() {
        return getText(totalLabel);
    }

    /**
     * Extrait le montant numérique du sous-total
     * @return Montant du sous-total
     */
    public double getSubtotalAmount() {
        String subtotal = getSubtotal();
        // Extrait le montant (ex: "Item total: $29.99" -> 29.99)
        String amount = subtotal.replaceAll("[^0-9.]", "");
        return Double.parseDouble(amount);
    }

    /**
     * Extrait le montant numérique de la taxe
     * @return Montant de la taxe
     */
    public double getTaxAmount() {
        String tax = getTax();
        String amount = tax.replaceAll("[^0-9.]", "");
        return Double.parseDouble(amount);
    }

    /**
     * Extrait le montant numérique du total
     * @return Montant total
     */
    public double getTotalAmount() {
        String total = getTotal();
        String amount = total.replaceAll("[^0-9.]", "");
        return Double.parseDouble(amount);
    }

    /**
     * Clique sur le bouton "Finish" pour finaliser la commande
     * @return Instance de CheckoutCompletePage
     */
    public CheckoutCompletePage clickFinish() {
        click(finishButton);
        System.out.println("✓ Commande finalisée");
        return new CheckoutCompletePage(driver);
    }

    /**
     * Clique sur le bouton "Cancel"
     * @return Instance de ProductsPage
     */
    public ProductsPage clickCancel() {
        click(cancelButton);
        System.out.println("✓ Annulation du checkout");
        return new ProductsPage(driver);
    }
}