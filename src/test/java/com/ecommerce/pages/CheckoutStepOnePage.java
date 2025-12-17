package com.ecommerce.pages;

import com.ecommerce.base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * Page Object pour la première étape du checkout (informations client)
 */
public class CheckoutStepOnePage extends BasePage {

    // Localisateurs des éléments
    @FindBy(className = "title")
    private WebElement pageTitle;

    @FindBy(id = "first-name")
    private WebElement firstNameField;

    @FindBy(id = "last-name")
    private WebElement lastNameField;

    @FindBy(id = "postal-code")
    private WebElement postalCodeField;

    @FindBy(id = "continue")
    private WebElement continueButton;

    @FindBy(id = "cancel")
    private WebElement cancelButton;

    @FindBy(css = "[data-test='error']")
    private WebElement errorMessage;

    /**
     * Constructeur
     * @param driver Instance du WebDriver
     */
    public CheckoutStepOnePage(WebDriver driver) {
        super(driver);
    }

    /**
     * Vérifie si la page de checkout step 1 est affichée
     * @return true si la page est affichée
     */
    public boolean isCheckoutStepOnePageDisplayed() {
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
     * Saisit le prénom
     * @param firstName Prénom
     */
    public void enterFirstName(String firstName) {
        type(firstNameField, firstName);
        System.out.println("✓ Prénom saisi: " + firstName);
    }

    /**
     * Saisit le nom de famille
     * @param lastName Nom de famille
     */
    public void enterLastName(String lastName) {
        type(lastNameField, lastName);
        System.out.println("✓ Nom saisi: " + lastName);
    }

    /**
     * Saisit le code postal
     * @param postalCode Code postal
     */
    public void enterPostalCode(String postalCode) {
        type(postalCodeField, postalCode);
        System.out.println("✓ Code postal saisi: " + postalCode);
    }

    /**
     * Remplit tous les champs du formulaire
     * @param firstName Prénom
     * @param lastName Nom de famille
     * @param postalCode Code postal
     */
    public void fillCheckoutInformation(String firstName, String lastName, String postalCode) {
        enterFirstName(firstName);
        enterLastName(lastName);
        enterPostalCode(postalCode);
        System.out.println("✓ Formulaire de checkout rempli");
    }

    /**
     * Clique sur le bouton "Continue"
     * @return Instance de CheckoutStepTwoPage
     */
    public CheckoutStepTwoPage clickContinue() {
        click(continueButton);
        System.out.println("✓ Passage à l'étape suivante du checkout");
        return new CheckoutStepTwoPage(driver);
    }

    /**
     * Remplit le formulaire et continue
     * @param firstName Prénom
     * @param lastName Nom de famille
     * @param postalCode Code postal
     * @return Instance de CheckoutStepTwoPage
     */
    public CheckoutStepTwoPage completeCheckoutStepOne(String firstName, String lastName, String postalCode) {
        fillCheckoutInformation(firstName, lastName, postalCode);
        return clickContinue();
    }

    /**
     * Clique sur le bouton "Cancel"
     * @return Instance de CartPage
     */
    public CartPage clickCancel() {
        click(cancelButton);
        System.out.println("✓ Annulation du checkout");
        return new CartPage(driver);
    }

    /**
     * Récupère le message d'erreur
     * @return Texte du message d'erreur
     */
    public String getErrorMessage() {
        if (isDisplayed(errorMessage)) {
            return getText(errorMessage);
        }
        return "";
    }
}