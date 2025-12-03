package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.List;

import static org.openqa.selenium.By.cssSelector;

public class ProductPage {

    @FindBy(xpath = "//div[@class='inventory_item_price']")
    private List<WebElement> listPrix;

    @FindBy(id ="add-to-cart-sauce-labs-bike-light")
    private WebElement button1;

    @FindBy(id ="add-to-cart-sauce-labs-bolt-t-shirt")
    private WebElement button2;

    @FindBy(xpath = "//a[@class='shopping_cart_link']")
    private WebElement panier;
   // @FindBy(xpath = "//select[contains(@class,'product_sort_container')]")
    @FindBy(className = "product_sort_container")
    private WebElement selectElement;

    private WebDriver driver;

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public void filtreLowToHigh() {

        Select select = new Select(selectElement);
        select.selectByValue("lohi");   // pour sélectionner Name (A to Z)


    }
    public void filtreHighToLow() {

        Select select = new Select(selectElement);
        select.selectByValue("hilo");   // pour sélectionner Name (A to Z)


    }


    public boolean estAOrdreCroissant() {
        List<Double> list = new ArrayList<>();
        for (WebElement element : listPrix) {
            list.add(Double.valueOf(element.getText().replace("$", "")));
        }

        for (int i = 0; i < list.size() - 1; i++) {
            if (list.get(i) > list.get(i + 1)) return false;
        }
        return true;
    }
    public boolean estAOrdreDeCroissant() {
        List<Double> list = new ArrayList<>();
        for (WebElement element : listPrix) {
            list.add(Double.valueOf(element.getText().replace("$", "")));
        }

        for (int i = 0; i < list.size() - 1; i++) {
            if (list.get(i) < list.get(i + 1)) return false;
        }
        return true;

    }



    public void addToCart1() { button1.click(); }
    public void addToCart2() { button2.click(); }
    public String afficherPanier() { return panier.getText(); }


}
