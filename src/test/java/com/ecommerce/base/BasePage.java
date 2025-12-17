package com.ecommerce.base;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.PageFactory;

import java.time.Duration;

/**
 * Classe de base pour toutes les Page Objects
 * Contient les méthodes communes pour interagir avec les éléments web
 */
public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    /**
     * Constructeur
     * @param driver Instance du WebDriver
     */
    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    /**
     * Clique sur un élément
     * @param locator Localisateur de l'élément
     */
    protected void click(By locator) {
        waitForElementToBeClickable(locator);
        driver.findElement(locator).click();
    }

    /**
     * Clique sur un WebElement
     * @param element WebElement à cliquer
     */
    protected void click(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element));
        element.click();
    }

    /**
     * Saisit du texte dans un champ
     * @param locator Localisateur du champ
     * @param text Texte à saisir
     */
    protected void type(By locator, String text) {
        waitForElementToBeVisible(locator);
        WebElement element = driver.findElement(locator);
        element.clear();
        element.sendKeys(text);
    }

    /**
     * Saisit du texte dans un WebElement
     * @param element WebElement du champ
     * @param text Texte à saisir
     */
    protected void type(WebElement element, String text) {
        wait.until(ExpectedConditions.visibilityOf(element));
        element.clear();
        element.sendKeys(text);
    }

    /**
     * Récupère le texte d'un élément
     * @param locator Localisateur de l'élément
     * @return Texte de l'élément
     */
    protected String getText(By locator) {
        waitForElementToBeVisible(locator);
        return driver.findElement(locator).getText();
    }

    /**
     * Récupère le texte d'un WebElement
     * @param element WebElement
     * @return Texte de l'élément
     */
    protected String getText(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
        return element.getText();
    }

    /**
     * Vérifie si un élément est affiché
     * @param locator Localisateur de l'élément
     * @return true si l'élément est affiché
     */
    protected boolean isDisplayed(By locator) {
        try {
            waitForElementToBeVisible(locator);
            return driver.findElement(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Vérifie si un WebElement est affiché
     * @param element WebElement
     * @return true si l'élément est affiché
     */
    protected boolean isDisplayed(WebElement element) {
        try {
            wait.until(ExpectedConditions.visibilityOf(element));
            return element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Attend que l'élément soit visible
     * @param locator Localisateur de l'élément
     */
    protected void waitForElementToBeVisible(By locator) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /**
     * Attend que l'élément soit cliquable
     * @param locator Localisateur de l'élément
     */
    protected void waitForElementToBeClickable(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    /**
     * Récupère le titre de la page
     * @return Titre de la page
     */
    protected String getPageTitle() {
        return driver.getTitle();
    }

    /**
     * Récupère l'URL actuelle
     * @return URL actuelle
     */
    protected String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}