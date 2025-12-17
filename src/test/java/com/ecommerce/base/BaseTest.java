package com.ecommerce.base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import java.time.Duration;

/**
 * Classe de base pour tous les tests
 * Gère l'initialisation et la fermeture du WebDriver
 */
public class BaseTest {

    protected WebDriver driver;
    protected String baseUrl = "https://www.saucedemo.com"; // Site de demo pour tests

    /**
     * Initialise le WebDriver avant chaque test
     * @param browser Navigateur à utiliser (chrome, firefox, edge)
     */
    @BeforeMethod
    @Parameters("browser")
    public void setUp(String browser) {
        // Initialiser le driver selon le navigateur choisi
        driver = initializeDriver(browser);

        // Configuration des timeouts
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));

        // Maximiser la fenêtre
        driver.manage().window().maximize();

        // Naviguer vers l'URL de base
        driver.get(baseUrl);
    }

    /**
     * Initialise le WebDriver selon le navigateur spécifié
     * @param browser Nom du navigateur
     * @return WebDriver initialisé
     */
    private WebDriver initializeDriver(String browser) {
        WebDriver driver;

        switch (browser.toLowerCase()) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                ChromeOptions chromeOptions = new ChromeOptions();
                chromeOptions.addArguments("--remote-allow-origins=*");
                chromeOptions.addArguments("--disable-blink-features=AutomationControlled");
                driver = new ChromeDriver(chromeOptions);
                break;

            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                driver = new FirefoxDriver();
                break;

            case "edge":
                WebDriverManager.edgedriver().setup();
                driver = new EdgeDriver();
                break;

            default:
                throw new IllegalArgumentException("Navigateur non supporté: " + browser);
        }

        return driver;
    }

    /**
     * Ferme le WebDriver après chaque test
     */
    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Pause l'exécution pendant un certain temps
     * @param milliseconds Temps en millisecondes
     */
    protected void waitFor(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}