package tests;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.support.FindBy;
import utils.LogOutPage;
import utils.LoginPage;
import utils.ProductPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SauceDemoTest {

    private static ChromeDriver driver;
    private static LoginPage loginPage;
    private static LogOutPage logoutPage;
    private static ProductPage productPage;
    private static FirefoxDriver driver1;




    @BeforeAll

    public static void setup() {
        // Installer ChromeDriver automatiquement
        WebDriverManager.chromedriver().setup();

        // Options Chrome (headless recommandé)
        ChromeOptions options = new ChromeOptions();
      /*  options.addArguments("--headless=new"); // mode headless moderne
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");

       */




        // Initialisation du driver Chrome
        driver = new ChromeDriver(options);
        driver.get("""
                https://saucedemo.com/""");


        driver.manage().window().maximize();

        // Initialisation des pages
        loginPage = new LoginPage(driver);
        productPage = new ProductPage(driver);
        logoutPage = new LogOutPage(driver);

    }




    /*@AfterAll
    public static void teardown() {
        if (driver != null) driver.quit();
    }*/

    @Test
    public void testLogin() {
        loginPage.loginAsUser();
        assertEquals("https://www.saucedemo.com/inventory.html", productPage.getCurrentUrl());
    }



    @Test
    public void testFiltrerCroissant() {

        System.out.println(driver.getCurrentUrl());
        productPage.filtreLowToHigh();
        assertTrue(productPage.estAOrdreCroissant());

    }

   @Test
    public void testFiltrerDeCroissant() {
        productPage.filtreHighToLow();
        assertTrue(productPage.estAOrdreDeCroissant());
    }

    @Test
    public void testAjouterAuPanier() {
        //loginPage.loginAsUser();
        System.out.println(driver.getCurrentUrl());
        productPage.addToCart1();
        assertEquals("1", productPage.afficherPanier());


       // productPage.addToCart2();

       // assertEquals("2", productPage.afficherPanier());
    }


    /*@Test
    public void testLogOut()
    {
        logoutPage.logoutAsUser();
        assertEquals("https://www.saucedemo.com/", logoutPage.getCurrentUrl());


    }

     */
}
