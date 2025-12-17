package com.ecommerce.pages;

import com.ecommerce.base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * Page Object pour la page de confirmation de commande
 */
public class CheckoutCompletePage extends BasePage {

    // Localisateurs des éléments
    @FindBy(className = "title")
    private WebElement pageTitle;

    @FindBy(className = "complete-header")
    private WebElement completeHeader;

    @FindBy(className = "complete-text")
    private WebElement completeText;

    @FindBy(id = "back-to-products")
    private WebElement backHomeButton;

    @FindBy(className = "pony_express")
    private WebElement confirmationImage;

    /**
     * Constructeur
     * @param driver Instance du WebDriver
     */
    public CheckoutCompletePage(WebDriver driver) {
        super(driver);
    }

    /**
     * Vérifie si la page de confirmation est affichée
     * @return true si la page est affichée
     */
    public boolean isCheckoutCompletePageDisplayed() {
        return isDisplayed(pageTitle) && isDisplayed(completeHeader);
    }

    /**
     * Récupère le titre de la page
     * @return Titre de la page
     */
    public String getPageTitleText() {
        return getText(pageTitle);
    }

    /**
     * Récupère le message de confirmation principal
     * @return Message de confirmation
     */
    public String getConfirmationHeader() {
        return getText(completeHeader);
    }

    /**
     * Récupère le texte de confirmation détaillé
     * @return Texte de confirmation
     */
    public String getConfirmationText() {
        return getText(completeText);
    }

    /**
     * Vérifie si la commande a été complétée avec succès
     * @return true si la commande est complétée
     */
    public boolean isOrderComplete() {
        String header = getConfirmationHeader();
        return header.toLowerCase().contains("thank you") ||
                header.toLowerCase().contains("complete");
    }

    /**
     * Vérifie si l'image de confirmation est affichée
     * @return true si l'image est affichée
     */
    public boolean isConfirmationImageDisplayed() {
        return isDisplayed(confirmationImage);
    }

    /**
     * Clique sur le bouton "Back Home" pour retourner à la page des produits
     * @return Instance de ProductsPage
     */
    public ProductsPage clickBackHome() {
        click(backHomeButton);
        System.out.println("✓ Retour à la page d'accueil");
        return new ProductsPage(driver);
    }

    /**
     * Récupère toutes les informations de confirmation
     * @return Tableau contenant [titre, header, texte]
     */
    public String[] getAllConfirmationInfo() {
        return new String[] {
                getPageTitleText(),
                getConfirmationHeader(),
                getConfirmationText()
        };
    }
}