package pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

    @FindBy(css = "nav.navbar")
    private WebElement navbar;

    @FindBy(css = ".user-info span:first-child")
    private WebElement usernameSpan;

    @FindBy(css = "form[action='/logout'] button[type='submit']")
    private WebElement signOutButton;

    @FindBy(css = "form[action='/numbers'] button")
    private WebElement calculationsButton;


    public HomePage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoggedIn() {
        try {
            return navbar.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getUsernameText() {
        return usernameSpan.getText();
    }

    public void clickSignOut() {
        signOutButton.click();
    }

    public void clickCalculations() {
        calculationsButton.click();
    }
}