package pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

    // Locator'ius pakeisk pagal egzamino aplikaciją (F12 -> Inspect)
    @FindBy(linkText = "Login")
    private WebElement loginLink;

    @FindBy(linkText = "Register")
    private WebElement registerLink;

    @FindBy(linkText = "Logout")
    private WebElement logoutLink;

    @FindBy(css = ".welcome-message")
    private WebElement welcomeMessage;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void clickLoginLink() {
        loginLink.click();
    }

    public void clickRegisterLink() {
        registerLink.click();
    }

    public void clickLogoutLink() {
        logoutLink.click();
    }

    public boolean isLoggedIn() {
        try {
            return welcomeMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isLoginLinkVisible() {
        try {
            return loginLink.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
