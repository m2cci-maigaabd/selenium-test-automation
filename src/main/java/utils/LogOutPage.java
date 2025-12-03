package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LogOutPage {

    @FindBy(id ="react-burger-menu-btn")
    private WebElement button1;
    @FindBy(id="logout_sidebar_link")
    private WebElement logout;

    private WebDriver driver;

    public LogOutPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    
    public void logoutAsUser() {
        button1 .click();
        logout.click();
    }
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
    
}
