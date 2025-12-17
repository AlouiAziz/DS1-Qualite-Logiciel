package com.ecommerce.pages;

import com.ecommerce.base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * Page Object pour la page de connexion
 */
public class LoginPage extends BasePage {

    // Localisateurs des éléments
    @FindBy(id = "user-name")
    private WebElement usernameField;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(id = "login-button")
    private WebElement loginButton;

    @FindBy(css = "[data-test='error']")
    private WebElement errorMessage;

    /**
     * Constructeur
     * @param driver Instance du WebDriver
     */
    public LoginPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Saisit le nom d'utilisateur
     * @param username Nom d'utilisateur
     */
    public void enterUsername(String username) {
        type(usernameField, username);
        System.out.println("✓ Nom d'utilisateur saisi: " + username);
    }

    /**
     * Saisit le mot de passe
     * @param password Mot de passe
     */
    public void enterPassword(String password) {
        type(passwordField, password);
        System.out.println("✓ Mot de passe saisi");
    }

    /**
     * Clique sur le bouton de connexion
     */
    public void clickLoginButton() {
        click(loginButton);
        System.out.println("✓ Clic sur le bouton Login");
    }

    /**
     * Effectue une connexion complète
     * @param username Nom d'utilisateur
     * @param password Mot de passe
     * @return Instance de ProductsPage
     */
    public ProductsPage login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
        System.out.println("✓ Connexion effectuée");
        return new ProductsPage(driver);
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

    /**
     * Vérifie si la page de connexion est affichée
     * @return true si la page est affichée
     */
    public boolean isLoginPageDisplayed() {
        return isDisplayed(loginButton) && isDisplayed(usernameField);
    }
}